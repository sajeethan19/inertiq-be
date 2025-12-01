import express, {json} from 'express';
import dotenv from 'dotenv';
import cors from 'cors';
import {timeLogger} from "sj-node";
import studentRouter from './routes/students-routes.js';

dotenv.config()

const app = express();
const PORT = process.env.PORT;
const ENV = process.env.ENV || 'development';
// const allowedOrigins = [];
const corsOption = {
    credentials:true,
    origin:'*'
    // origin: function (origin, callback) {
    //     if (!origin || allowedOrigins.includes(origin)) {
    //         callback(null, true);
    //     } else {
    //         callback(new Error('You are not invited!'));
    //     }
    // }
}


app.use(json());
app.use(cors(corsOption))
app.use('/students', studentRouter)

app.listen(PORT, () => {
    timeLogger({
        incident: `Inertiq ${ENV} server listening on port ${PORT}`,
    });
})
