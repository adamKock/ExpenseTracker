<template>
  <div class="chart-container">
     <canvas id="myChartBarChartTwo"></canvas>
  </div>

</template>

<script>
import { Chart } from 'chart.js/auto';


export default {
  mounted() {
    this.fetchDataAndCreateChart();
  },

  methods:{
    //aim is to get popular transactions 
      //Need to read each item in the json and go through each category in the json
      //each time the category are found add to a total example gym was found 50 times  but nails was found once 

    async fetchDataAndCreateChart(){
      const response = await fetch('http://localhost:8080/expense/getAllExpenses');

      if(!response.ok){
        throw new Error ('Failed to get data ')
      }

      const apiData = await response.json(); 
      const categoryTotals = {}; 

      
      for(const item of apiData){
        const category = item.category; 

        if(!categoryTotals[category]){
        categoryTotals[category] =1; 
        }else{
          categoryTotals[category] +=1; 
        }
      }
console.log(categoryTotals);

  const ctx = document.getElementById('myChartBarChartTwo');
    new Chart(ctx, {
      type: 'bar',
      data: {
         
        datasets: [{
          label: 'Categories',
          data: categoryTotals,
          borderWidth: 1
        }]
      },
      options: { 
        responsive: false, 
    maintainAspectRatio: false}
    })
    }

  }

  
  }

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

