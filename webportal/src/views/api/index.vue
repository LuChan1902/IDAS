<template>
    <div class="app-container"> 
      <div class="chart-container">
        <!-- <ShotTable
          id="shotTable"
          height="100%" width="100%"
        /> -->
        <CampaignLine
          id="campaignline"
          height="100%" width="100%"
        />
      </div>  
    </div>
</template>
  
<script setup lang="ts">
// import ShotTable from './shottable/ShotTable.vue';
import CampaignLine from './campaignline/CampaignLine.vue';
</script>