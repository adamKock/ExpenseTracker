<template>
  <div class="chart-container">
     <canvas id="myChart"></canvas>
  </div>

</template>

<script>
import { Chart } from 'chart.js/auto';


export default {
  mounted() {
  this.fetchDataAndCreateChart();
}, 

methods:{
  async fetchDataAndCreateChart(){
  const response = await fetch('http://localhost:8080/expense/getAllExpenses');

  if(!response.ok){
    throw new Error('Failed to get data')
  }

  const apiData = await response.json(); 

  const chartValues = apiData.map(item => item.amount); // Example
  const chartLabels = apiData.map(item => item.category); // Example

  const ctx = document.getElementById('myChart');
    new Chart(ctx, {
      type: 'bar',
      data: {
        labels: chartLabels,
        datasets: [{
          label: 'Total Money Spent Per Category ',
          data: chartValues,
          borderWidth: 1
        }]
      },
      options: { 
        responsive: false, 
    maintainAspectRatio: false}
    });

  }

}
};
</script>

<style >
canvas {
   width: 100% !important;
  height: 100% !important;

 
}
.chart-container{
width:100%; 
height:100%; 

}
</style>

