<template>
    <div class="app-container"> 
          <div class="chart-container">
            <dashPigchart
                id="dashPigchart"
                height="90%" width="100%"
            />
        </div>  
    </div>
</template>
<script setup lang="ts">
    import dashPigchart from '../chart/dashPigchart.vue';
</script>