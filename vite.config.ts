import { svelekit } from '@sveltejs/kit/vite';
import { defineConfig } from 'vite';

export default defineConfig({
    plugins: [svelekit()],
    server:{
        watch:{
            usePolling: true
        },
        host: true
    }
})