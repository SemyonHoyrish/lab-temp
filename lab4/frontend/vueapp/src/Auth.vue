<script setup>
    import { ref, inject } from 'vue';

    const authRequired = inject('authRequired');
    const url = inject('apiUrl');

    const login = ref('');
    const password = ref('');

    const err = ref('');

    const doLogin = async () => {
        err.value = "";
        if (!login.value) {
            err.value = "login is empty";
            return;
        }
        if (!password.value) {
            err.value = "password is empty";
            return;
        }

        try {
            const result = await fetch(url + "token", {method: "POST", credentials: 'include', headers: {"Content-Type": "application/json"}, body: JSON.stringify({login: login.value, password: password.value})});
            if (result.status === 200) {
                authRequired.value = false;
            } else {
                err.value = await result.text();
            }
        } catch (e) {
            console.error("Error: ", e);
            err.value = "External: " + e;
        }
    };

    const doRegister = async () => {
        err.value = "";
        if (!login.value) {
            err.value = "login is empty";
            return;
        }
        if (!password.value) {
            err.value = "password is empty";
            return;
        }

        try {
            const result = await fetch(url + "user", {method: "POST", credentials: 'include', headers: {"Content-Type": "application/json"}, body: JSON.stringify({login: login.value, password: password.value})});
            if (result.status === 200) {
                authRequired.value = false;
            } else {
                err.value = await result.text();
            }
        } catch (e) {
            console.error("Error: ", e);
            err.value = "External: " + e;
        }
    };
</script>

<template>
    <div class="container">
        <span v-if="err.length > 0" class="error-msg">ERROR: {{ err }}</span>
        <form class="form">
            <input type="text" placeholder="login" v-model="login" />
            <input type="password" placeholder="password" v-model="password" />
            <input type="submit" value="login" @click.prevent="doLogin" />
            <input type="submit" value="register" @click.prevent="doRegister" />
        </form>
    </div>
</template>

<style scoped>
.container {
    width: 420px;
    margin: 20px auto;
    background-color: var(--color-light);

    padding: 20px 40px;
    border-radius: 25px;
}

.error-msg {
    display: block;
    margin-bottom: 10px;
    color: var(--color-red);
}

.form {
    display: flex;
    flex-direction: column;
}

.form input {
    background-color: var(--color-background);
    color: var(--color-dark);
    margin-bottom: 15px;
    padding: 5px 15px;
    border: none;
    border-radius: 5px;
    outline: none;
}
.form input[type=submit] {
    cursor: pointer;
}
.form input[type=submit]:hover {
    background-color: var(--color-medium);
    color: var(--color-white);
}
.form input:last-child {
    margin-bottom: 0;
}
.form input::placeholder {
    color: var(--color-dark);
}


@media screen and (max-width: 747px) {
    .container {
        width: 300px;
    }
    .form {
        font-size: 12px;
    }
}

</style>

