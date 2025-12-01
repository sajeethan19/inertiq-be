import dotenv from 'dotenv';
dotenv.config();

export const databaseConfigs = {
    poolConfig: {
        user: process.env.IDB_USER,
        password: process.env.IDB_PASSWORD,
        host: process.env.IDB_HOST,
        port: parseInt(process.env.IDB_PORT),
        database: process.env.IDB_DB_NAME
    },
}