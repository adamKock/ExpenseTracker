<template>
  <div class="chart-container">
     <canvas id="linecharttwo"></canvas>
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
       const response = await fetch('http://localhost:8080/expense/getAllExpenses'); //Hits endpoint to get all data 

  if(!response.ok){
    throw new Error('Failed to get data')
  }

  const apiData = await response.json(); //puts the data into an array 
  const monthlyExpenses = Array(12).fill(0); //create blank array of monthly expenses and set each index to 0
  for(const item of apiData){ //create for each loop to go through each item in the api data array
    const [year, month, day] = item.date.split("-").map(Number); //splits the first items date up to yy, mm,dd
    monthlyExpenses[month-1] += item.amount;//Adds the item.amount for each item per month to the monthly expenses array we do -1 as arrays start at 0
  }
  const ctx = document.getElementById('linecharttwo');
  const salaries = Array(12).fill(6200); //basic const array for combines salaries

    
const labels= ['January', 'February', 'March', 'April', 'May', 'June', 
             'July', 'August', 'September', 'October', 'November', 'December'];
const data = {
  labels: labels,
  datasets: [{
    label: 'Our Salaries Combined ',
    data: salaries,
    fill: false,
    borderColor: 'rgb(75, 192, 192)',
    tension: 0.1
  },
  {
    label: 'Total Monthly Expenses ',
    data: monthlyExpenses,
    fill: false,
    borderColor: 'rgb(75, 192, 19)',
    tension: 0.1
  }


]
};

const config = {
  type: 'line',
  data: data,
  options: { responsive: true }
};
    new Chart(ctx, config);


    }
  }
}
 
 
  




</script>

<style >
canvas {
   width: 100% !important;
  height: 100% !important;
  display: block;
 
}
.chart-container{
width:550px; 
height:350px; 
margin: 0; 
}
</style>

