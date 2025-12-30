<script setup>
    import { ref, inject, onMounted, provide } from 'vue';
    import Canvas from './components/Canvas.vue';
    import Logout from './components/Logout.vue';

    const authRequired = inject('authRequired');
    const url = inject('apiUrl');

    const xValues = [-4, -3, -2, -1, 0, 1, 2, 3, 4];
    const rValues = [-4, -3, -2, -1, 0, 1, 2, 3, 4];
    const yLimits = [-5, 5];

    const xSelected = ref(0);
    const rSelected = ref(0);
    const ySelected = ref();

    const dots = ref([]);
    const loading = ref(true);

    const err = ref('');

    const fetchDots = async () => {
        try {
            const result = await fetch(url + "dots", {"method": "GET", credentials: 'include'});

            if (result.status === 200) {
                dots.value = await result.json();
            } else if (result.status === 401) {
                authRequired.value = true;
            }
        } catch (e) {
            console.error("Error: ", e);
            err.value = e;
        } finally {
            loading.value = false;
        }
    };
    onMounted(() => {
        fetchDots();
    });

    const sendDot = async (x, y, r) => {
        err.value = "";
        try {
            if (isNaN(parseFloat(y)) || parseFloat(y) < yLimits[0] || parseFloat(y) > yLimits[1]) {
                err.value = "bad y value";
                return;
            }

            const result = await fetch(url + "dot", {method: "POST", credentials: 'include', headers: {"Content-Type": "application/json"}, body: JSON.stringify({x: x.toString(), y: y, r: r.toString()})});

            if (result.status === 200) {
                const res = await result.json();
                dots.value.push(res);
            } else if (result.status === 401) {
                authRequired.value = true;
            } else {
                err = await result.text();
            }
        } catch (e) {
            console.error("Error: ", e);
            err.value = e;
        }

    }
    const doSend = async () => {
        await sendDot(xSelected.value, ySelected.value, rSelected.value);
    }
    provide('sendDot', sendDot);



    const events = ref([]);
    const evtSource = new EventSource(url + "sse");
    evtSource.onmessage = (event) => {events.value.push(event.data)};
</script>

<template>
    <div class="logout">
        <Logout />
    </div>
    <div class="container">
        <div class="controls">
            <span v-if="err.length > 0" class="error-msg">{{ err }}</span>

            <Canvas :r="rSelected" :dots="dots" />

            <form class="form">
                <div class="input-wrapper">
                    <span>X: </span>
                    <div class="input-row" v-for="(x, idx) in xValues">
                        <div>
                            <input type="radio" :value="x" :id="'x-' + idx" v-model="xSelected" />
                            <label :for="'x-' + idx">{{x}}</label>
                        </div>
                    </div>
                </div>

                <div class="input-wrapper">
                    <span>Y: </span>
                    <input type="text" id="y" v-model="ySelected" :placeholder="yLimits[0] + ' .. ' + yLimits[1]" />
                </div>

                <div class="input-wrapper">
                    <span>R: </span>
                    <div class="input-row" v-for="(r, idx) in rValues">
                        <div>
                            <input type="radio" :value="r" :id="'r-' + idx" v-model="rSelected" />
                            <label :for="'r-' + idx">{{r}}</label>
                        </div>
                    </div>
                </div>

                <input type="submit" value="send" @click.prevent="doSend" />

            </form>
        </div>

        <div class="results">
            <table border=1>
                <tr>
                    <td>X</td>
                    <td>Y</td>
                    <td>R</td>
                    <td>Hit</td>
                </tr>

                <tr v-if="loading">
                    <td colspan="4" style="text-align: center;">
                        Loading...
                    </td>
                </tr>

                <tr v-for="dot in dots">
                    <td>{{dot.x}}</td>
                    <td>{{dot.y}}</td>
                    <td>{{dot.r}}</td>
                    <td>{{dot.hit ? "yes" : "no"}}</td>
                </tr>
            </table>
        </div>
    </div>

    <div class="event-messages">
        Events:
        <span class="event-message" v-for="e in events">{{ e }}</span>
    </div>
</template>

<style scoped>
.container {
    min-width: 1000px;
    max-width: 90%;
    margin: 20px auto;
    background-color: var(--color-light);

    padding: 20px 40px;
    border-radius: 25px;

    display: flex;

    font-size: 15px;
}

.logout {
    margin-left: 50%;
    transform: translateX(-50%);
    margin-top: 20px;
}

.error-msg {
    display: block;
    color: var(--color-red);
}

.controls {
    width: 50%;

    .input-row {
        display: inline-block;
    }
    label {
        padding-left: 5px;
        padding-right: 5px;
        margin-right: 5px;
    }

    .input-wrapper {
        margin-bottom: 20px;
        line-height: 200%;
    }
    .input-wrapper:last-child {
        margin-bottom: 0;
    }

    input[type=submit], input[type=text] {
        padding: 5px 15px;
        outline: none;
    }

    .form {
        display: flex;
        flex-direction: column;

        margin-top: 20px;
    }
    .form input {
        background-color: var(--color-background);
        color: var(--color-dark);
        border: none;
        border-radius: 5px;
    }
    .form input[type=submit] {
        cursor: pointer;
    }
    .form input[type=submit]:hover {
        background-color: var(--color-medium);
        color: var(--color-white);
    }
    .form input::placeholder {
        color: var(--color-medium);
    }
}

.results {
    margin-left: 10px;
    width: 50%;
    table {
        width: 100%;

        td {
            max-width: 100px;
            overflow-x: scroll;
        }
    }
    max-height: 500px;
    overflow-y: scroll;
}

.event-messages {
    margin-left: 50%;
    transform: translateX(-50%);
    text-align: center;
}

.event-message {
    display: block;
}

@media screen and (max-width: 1125px) {
    .container {
        min-width: 650px;
        width: auto;
        font-size: 12px;
    }
    .controls {
        width: 50%;
        label {
            padding-left: 2px;
            padding-right: 2px;
        }
    }
    .results {
        width: 50%;
        table {
            td {
                max-width: 60px;
            }
        }
    }
}


@media screen and (max-width: 747px) {
    .container {
        min-width: 100%;
        flex-direction: column;
    }

    .controls {
        width: 100%;
    }
    .results {
        margin-top: 50px;
        width: 100%;
        max-height: 100%;
    }
}

</style>

