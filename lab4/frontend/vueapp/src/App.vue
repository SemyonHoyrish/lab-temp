<script setup>
    import Auth from './Auth.vue';
    import Main from './Main.vue';
    import { ref, provide } from 'vue';

    const authRequired = ref(false);
    provide('authRequired', authRequired);

    //provide('apiUrl', 'http://127.0.0.1:8080/api/');
    provide('apiUrl', 'http://localhost:16017/api/');
</script>

<template>
  <header>
    <h1 class="title">Semyon Hoyrish - Lab 4</h1>
    <h2 class="subtitle">291741</h2>
  </header>

  <main>
      <Auth v-if="authRequired" />
      <template v-else>
        <Main />
      </template>
  </main>
</template>

<style scoped>
header {
    background-color: #4E618D;
    color: #FFFFFF;
    padding: 20px;
    text-align: center;
}
.title {
    font-size: 32px;
}
.subtitle {
    font-size: 24px;
}

</style>
