import {Router} from 'express';

const router = Router();

router.post('/signup', (req, res) => {
    res.status(200).json({msg:'Hello World!'});
})

export default router;
