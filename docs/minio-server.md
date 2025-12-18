# 📘 MinIO Installation & HTTPS Setup on EC2 – Complete Study & Reference Guide

This document is a **full, step-by-step rewrite** of the MinIO setup process, including **commands, configurations, code snippets, and explanations**. It is designed to be used as:

* 📖 A **study guide**
* 🛠️ A **hands-on setup manual**
* 💼 A **portfolio / interview reference**

Domain used in examples:

```
inertiq.space
files.inertiq.space   → MinIO API
minio.inertiq.space   → MinIO Console
```

---

## 1️⃣ What Problem This Solves

Uploading images directly through a backend API does **not scale** well.

### ❌ Traditional Approach (Bad at Scale)

```
Client → Backend API → Disk
```

Problems:

* Backend threads blocked
* High memory usage
* Slow APIs
* Poor concurrency

### ✅ Modern Approach (Industry Standard)

```
Client → Object Storage (MinIO)
Backend → Generates presigned URLs only
```

MinIO acts like **AWS S3**, but runs on your own server.

---

## 2️⃣ Core Architecture

```
Internet (HTTPS)
        ↓
NGINX (443, SSL termination)
        ↓
MinIO API     → localhost:9000
MinIO Console → localhost:9001
```

Key principles:

* Backend never handles file bytes
* HTTPS handled by NGINX
* MinIO ports are private

---

## 3️⃣ Prerequisites

* Ubuntu EC2 instance
* Docker installed
* Domain name (`inertiq.space`)
* DNS access
* Ports 80 & 443 allowed in EC2 Security Group

---

## 4️⃣ Install Docker

```bash
sudo apt update
sudo apt install -y docker.io
sudo systemctl start docker
sudo systemctl enable docker
```

Verify:

```bash
docker --version
```

---

## 5️⃣ Prepare Storage Directory

MinIO stores objects on disk.

```bash
sudo mkdir -p /data/minio
sudo chown -R $USER:$USER /data/minio
```

Why:

* Persistent storage
* Easy to attach larger disks later

---

## 6️⃣ Run MinIO (Initial HTTP Setup)

```bash
docker run -d \
  --name minio \
  -e MINIO_ROOT_USER=minioadmin \
  -e MINIO_ROOT_PASSWORD=StrongPasswordHere123 \
  -v /data/minio:/data \
  -p 9000:9000 \
  -p 9001:9001 \
  minio/minio server /data --console-address ":9001"
```

Ports:

* 9000 → S3 API
* 9001 → Web Console

---

## 7️⃣ Access MinIO Console (HTTP)

```
http://<EC2_PUBLIC_IP>:9001
```

Login:

* Username: `minioadmin`
* Password: `StrongPasswordHere123`

---

## 8️⃣ DNS Configuration

Add **A records**:

```
inertiq.space        → EC2_PUBLIC_IP
files.inertiq.space  → EC2_PUBLIC_IP
minio.inertiq.space  → EC2_PUBLIC_IP
```

Verify:

```bash
ping files.inertiq.space
ping minio.inertiq.space
```

---

## 9️⃣ Install NGINX

```bash
sudo apt install -y nginx
sudo systemctl start nginx
```

Test:

```
http://inertiq.space
```

---

## 🔟 Install Certbot (Let’s Encrypt)

```bash
sudo apt install -y certbot python3-certbot-nginx
```

---

## 1️⃣1️⃣ Configure NGINX for MinIO

Create config file:

```bash
sudo nano /etc/nginx/sites-available/minio
```

Paste:

```nginx
server {
    listen 80;
    server_name files.inertiq.space;

    location / {
        proxy_pass http://localhost:9000;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;

        client_max_body_size 500M;
        proxy_connect_timeout 300;
        proxy_send_timeout 300;
        proxy_read_timeout 300;
    }
}

server {
    listen 80;
    server_name minio.inertiq.space;

    location / {
        proxy_pass http://localhost:9001;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

Enable:

```bash
sudo ln -s /etc/nginx/sites-available/minio /etc/nginx/sites-enabled/
sudo nginx -t
sudo systemctl reload nginx
```

---

## 1️⃣2️⃣ Enable HTTPS

```bash
sudo certbot --nginx \
  -d files.inertiq.space \
  -d minio.inertiq.space
```

Choose:

* Redirect HTTP → HTTPS

---

## 1️⃣3️⃣ Restart MinIO for HTTPS Awareness

Stop old container:

```bash
docker stop minio
docker rm minio
```

Run securely:

```bash
docker run -d \
  --name minio \
  -e MINIO_ROOT_USER=minioadmin \
  -e MINIO_ROOT_PASSWORD=StrongPasswordHere123 \
  -e MINIO_SERVER_URL=https://files.inertiq.space \
  -e MINIO_BROWSER_REDIRECT_URL=https://minio.inertiq.space \
  -v /data/minio:/data \
  -p 127.0.0.1:9000:9000 \
  -p 127.0.0.1:9001:9001 \
  minio/minio server /data --console-address ":9001"
```

---

## 1️⃣4️⃣ Firewall Hardening (Optional but Recommended)

```bash
sudo ufw allow 80
sudo ufw allow 443
sudo ufw deny 9000
sudo ufw deny 9001
```

---

## 1️⃣5️⃣ Create Bucket & App User

Via console:

```
https://minio.inertiq.space
```

Steps:

* Create bucket: `user-images`
* Create user: `app-user`
* Attach policy: `readwrite`

---

## 1️⃣6️⃣ Spring Boot – Generate Presigned URL

### Dependency

```xml
<dependency>
  <groupId>io.minio</groupId>
  <artifactId>minio</artifactId>
  <version>8.5.7</version>
</dependency>
```

### MinIO Client

```java
@Bean
public MinioClient minioClient() {
    return MinioClient.builder()
        .endpoint("https://files.inertiq.space")
        .credentials("app-user", "app-user-secret")
        .build();
}
```

### Presigned Upload URL

```java
public String generateUploadUrl(String path) {
    return minioClient.getPresignedObjectUrl(
        GetPresignedObjectUrlArgs.builder()
            .method(Method.PUT)
            .bucket("user-images")
            .object(path)
            .expiry(5, TimeUnit.MINUTES)
            .build()
    );
}
```

---

## 1️⃣7️⃣ Client Upload Example (JavaScript)

```js
await fetch(uploadUrl, {
  method: "PUT",
  body: file,
  headers: {
    "Content-Type": file.type
  }
});
```

---

## 1️⃣8️⃣ Key Security Lessons

* Never expose MinIO root user
* Use HTTPS always
* Keep buckets private
* Use short-lived presigned URLs
* Backend should handle metadata only

---

## 1️⃣9️⃣ What This Demonstrates Professionally

* Production-grade file upload design
* Secure infrastructure setup
* Reverse proxy & SSL knowledge
* Cloud + DevOps fundamentals

---

## ✅ Final Takeaway

This setup mirrors how **real-world systems** handle user images:

* Object storage for files
* Backend for auth & metadata
* HTTPS + reverse proxy
* Scalable and secure by design

---

📌 *Use this document for revision, interviews, and as a project README.*
