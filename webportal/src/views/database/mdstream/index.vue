<template>
    <div class="dashboard-container">
      <div class="chart-container">
        <DataStream
            id="dataStream"
            height="90%" width="100%"
        />
    </div> 
  </div>     
  </template>
  
  <script setup lang="ts">
  import DataStream from './datastream/DataStream.vue';
  </script>
