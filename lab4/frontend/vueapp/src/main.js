// import './assets/main.css'
import 'normalize.css';
import './assets/root.css';

import { createApp } from 'vue'
import App from './App.vue'

// import { Vue } from 'vue';
import VueCookies from 'vue-cookies'

// default options config: { expires: '1d', path: '/', domain: '', secure: '', sameSite: 'Lax' , partitioned: false}
// Vue.use(VueCookies, { expires: '7d'})

createApp(App).use(VueCookies).mount('#app')
