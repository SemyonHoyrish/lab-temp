<script setup>
    import { inject } from 'vue';

    const authRequired = inject('authRequired');
    const url = inject('apiUrl');
    
    const doLogout = async () => {
        try {
            const result = await fetch(url + "token", {method: "DELETE", credentials: 'include'});
            if (result.status === 200) {
                authRequired.value = true;
            } else {
                console.error(await result.text());
            }
        } catch (e) {
            console.error("Error: ", e);
        }

    };
</script>

<template>
    <button @click="doLogout">logout</button>
</template>

<style scoped>

button {
    margin-left: 50%;
    transform: translateX(-50%);

    background: none;
    border: none;
    outline: none;

    cursor: pointer;

    background-color: var(--color-light);
    padding: 5px 10px;
    border-radius: 5px;
}

</style>

