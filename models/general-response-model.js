import {responseMessage} from "../constants/responseMessage.js";

export const generalizeResponse = (params) => {
    return {
        code: params.code,
        message: params.message || responseMessage[params.code] || (params.code < 5000 ? 'failed' : 'success'),
        data: Object.fromEntries(Object.entries(params).filter(([k, v]) => !['code', 'message'].includes(k))),
    }
}
