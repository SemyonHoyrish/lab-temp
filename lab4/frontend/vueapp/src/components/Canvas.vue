<script setup>
    import { defineProps, ref, useTemplateRef, watch, watchEffect, inject } from 'vue';

    const { dots, r } = defineProps(['dots', 'r']);

    const canvas = useTemplateRef('canvas');

    const R = 100;

    watchEffect(() => {
        console.log('hi?', r, dots.length);

if (canvas.value === null) return;
// CANVAS
const ctx = canvas.value.getContext("2d");

const width = canvas.value.width;
const height = canvas.value.height;

ctx.fillStyle = "white";
ctx.fillRect(0, 0, width, height);

const center = [width / 2, height / 2];

const draw_arrow = (from, to) => {
    ctx.beginPath();
    ctx.moveTo(...from);
    ctx.lineTo(...to);

    const angle = Math.atan2(to[1] - from[1], to[0] - from[0]);
    const headlen = 10;
    ctx.lineTo(to[0] - headlen * Math.cos(angle - Math.PI / 6), to[1] - headlen * Math.sin(angle - Math.PI / 6));
    ctx.moveTo(...to);
    ctx.lineTo(to[0] - headlen * Math.cos(angle + Math.PI / 6), to[1] - headlen * Math.sin(angle + Math.PI / 6));

    ctx.stroke();
};

const reset = () => {
ctx.fillStyle = 'rgb(82,151,247)';

ctx.beginPath();
ctx.moveTo(...center);
ctx.arc(...center, R, -Math.PI / 2, 0, false);
ctx.closePath();
ctx.fill();

ctx.fillRect( center[0] - R/2, center[1], R / 2, R );

ctx.beginPath();
ctx.moveTo(...center);
ctx.lineTo(center[0] - R / 2, center[1]);
ctx.lineTo(center[0], center[1] - R/2);
ctx.lineTo(...center);
ctx.closePath();
ctx.fill();

const padding = 10;
ctx.stokeStyle = 'black';
ctx.fillStyle = 'black';
draw_arrow([center[0],height - padding],[center[0],0 + padding]);
draw_arrow([0 + padding,center[1]],[width - padding,center[1]]);
ctx.fillText( "X",  width - padding*2,center[1]+padding*2 );
ctx.fillText( "Y",  center[0]+padding,0+padding*2 );

const marksize = 3;
ctx.fillRect( center[0] + R/2 + marksize/2, center[1] - marksize/2, marksize,marksize );
ctx.fillRect( center[0] + R + marksize/2, center[1] - marksize/2, marksize,marksize );
ctx.fillRect( center[0] - R/2 - marksize/2, center[1] - marksize/2, marksize,marksize );
ctx.fillRect( center[0] - R - marksize/2, center[1] - marksize/2, marksize,marksize );

ctx.fillRect( center[0], center[1] - R/2 - marksize/2, marksize,marksize );
ctx.fillRect( center[0], center[1] - R - marksize/2, marksize,marksize );
ctx.fillRect( center[0], center[1] + R/2 - marksize/2, marksize,marksize );
ctx.fillRect( center[0], center[1] + R - marksize/2, marksize,marksize );

const textmargin = 15;
ctx.fillText( r/2,  center[0] + R/2, center[1] + textmargin );
ctx.fillText( r,    center[0] + R,   center[1] + textmargin );
ctx.fillText( -r/2, center[0] - R/2, center[1] + textmargin );
ctx.fillText( -r,   center[0] - R,   center[1] + textmargin );

ctx.fillText( r/2,  center[0] + textmargin/2, center[1] - R/2 + textmargin/4 );
ctx.fillText( r,    center[0] + textmargin/2, center[1] - R   + textmargin/4 );
ctx.fillText( -r/2, center[0] + textmargin/2, center[1] + R/2 + textmargin/4 );
ctx.fillText( -r,   center[0] + textmargin/2, center[1] + R   + textmargin/4 );


ctx.fillStyle = 'red';
};
reset();

const dot_r = 2;
const _draw_dot = (x,y) => {
    ctx.beginPath();
    ctx.arc(x,y,dot_r,0,2*Math.PI,false);
    ctx.closePath();
    ctx.fill();
};


const draw_dot = (x,y,_r,hit) => {
    ctx.fillStyle = hit ? 'green' : 'red';
    _draw_dot(center[0] + (x/r)*R, center[1] - (y/r)*R);
};

// CANVAS END

    if(!dots.length) return;
    for(let dot of dots) {
    draw_dot(dot.x, dot.y, dot.r, dot.hit);
    //console.log("drwaing", dot);
    }

    });


const sendDot = inject('sendDot');
const onClick = async (event) => {
    const ctx = canvas.value.getContext("2d");
    const width = canvas.value.width;
    const height = canvas.value.height;
    const center = [width / 2, height / 2];

    const rect = canvas.value.getBoundingClientRect();
    let x = event.clientX - rect.left;
    let y = event.clientY - rect.top;

    x = x/rect.width * width;
    y = y/rect.height * height;
    //console.log("clicked ", x, y, x/rect.width * width, rect);

    const pcoords = [ x - center[0], y - center[1] ];
    const coords = [ pcoords[0]/R*r, pcoords[1]/R*r * -1 ];

    await sendDot(coords[0], coords[1] , r);
};

</script>


<template>
    <canvas ref="canvas" width="500" height="300" @click="onClick">
    </canvas>
</template>

<style scoped>

canvas {
    width: 100%;
}

</style>

