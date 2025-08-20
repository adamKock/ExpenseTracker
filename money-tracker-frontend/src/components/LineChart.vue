<template>
  <div class="chart-container">
     <canvas id="myLineChart"></canvas>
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
   // What we want is the the total amount spent per month by category
   //First get all the data and filter by months ? then add the totals of that 
   //Then we have total amount spent say in august 
  // Step 1: Create an object to store totals by month and category



// Step 1: Create an object to store totals by month and category this is not an array but an object that can store values kinda like a hashmap it is used to store key value pairs
const monthlyTotals = {};

//run for each loop too loop through all the items inside the API Data (outcome of api call to end point returns array)
for (const item of apiData) {
  const [year, month, day] = item.date.split("-").map(Number); //splits the first items date up to yy, mm,dd
  const category = item.category; //creates a const called categorgy and = to the  times category
  const amount = item.amount; //creates a const called amount and = it to the  items amount. For each run of the loop it assigns it variables based on the amount and category

  if (!monthlyTotals[month]) {  // This line is saying if monthlytotals does not have a number in it then add it to the monthly totals objecty kinda hashmap if it does then it executes the next line
            monthlyTotals[month] = {};
          }
          monthlyTotals[month][category] = (monthlyTotals[month][category] || 0) + amount;//"This line gets the current total for the category in that month. If no total exists yet, it uses 0 as the starting value instead of undefined. Then it adds the new amount to that value and stores the result."

        }
  
  

console.log(monthlyTotals);

// Step 2: Get all unique categories
const allCategories = [...new Set(apiData.map(item => item.category))]; //This looks into api.data item.categories and splits them into a new array called all categories 

// Step 3: Prepare data for each category (12 months)
const datasets = allCategories.map(category => { //creates a function and repeats until it has gone through all categories the function is bellow 

  const monthlyData = Array(12).fill(0); // Initialize  monthly data with zeros for all months
  
  // Fill in the actual data for this category
  for (let month = 1; month <= 12; month++) {
    if (monthlyTotals[month] && monthlyTotals[month][category]) { //this is saying if monthly totals month object has a value in it eand monthly totals has month and category in it then go inside block
      monthlyData[month - 1] = monthlyTotals[month][category]; // when it goes into this block it says the monthly data aray month -1 as arrays start at 0 and then add the data from monthly totals month/category to the monthly data array
    } //
  }

  //function that takes the category and assigns it to a colour so they are not random unless it can't find it then assign random as the fail safe
  function selectColourPerCategory(category){
    switch (category) {
    case 'Gym': return 'rgba(255, 99, 132, 0.7)';
    case 'Golf': return'rgba(25, 99, 132, 0.7)';
    case 'Hair': return'rgba(25, 99, 132, 0.7)';
    case 'Clothes': return'rgba(25, 99, 132, 0.7)';
    case 'Food': return'rgba(25, 99, 132, 0.7)';
    case 'Skincare': return'rgba(25, 99, 132, 0.7)';
    case 'Travel': return'rgba(25, 99, 132, 0.7)';
    case 'Eating-Drinking-Out': return'rgba(24, 99, 132, 0.7)';
    case 'Bills': return 'rgba(251, 99, 132, 0.7)';
    default: return `rgba(${Math.random() * 255}, ${Math.random() * 255}, ${Math.random() * 255}, 0.7)`;

  }

  }

 const categoryColor = selectColourPerCategory(category);
  
  return { //returns values so datasets can be used in the chart.js and then goes through the the system again for each categories 
    label: category,
    data: monthlyData,
    borderColor: categoryColor,
    backgroundColor: categoryColor.replace('0.7', '0.2'),
    borderWidth: 2,
    tension: 0.3
  };
})
// Step 4: Create the chart
const ctx = document.getElementById('myLineChart');
new Chart(ctx, {
  type: 'line',
  data: {
    labels: ['January', 'February', 'March', 'April', 'May', 'June', 
             'July', 'August', 'September', 'October', 'November', 'December'],
    datasets: datasets
    
  },
  options: { 
    responsive: false, 
    maintainAspectRatio: false,

      interaction: {
      intersect: false,
      mode: 'index'  // Shows tooltip for all datasets at that index (month)
    },
 
    scales: {
      y: {
        beginAtZero: true,
        title: {
          display: true,
          text: 'Amount Spent (£)'
        }
      },
      x: {
        title: {
          display: true,
          text: 'Month'
        }
      }
    }
  }
});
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

