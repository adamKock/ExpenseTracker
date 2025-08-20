<template>
  <div>
      <nav class="nav-bar">
      <router-link to="/" class="nav-link">Home</router-link>
      <router-link to="/AddExpense" class="nav-link">Add Expense</router-link>
     </nav>

     <div class="main">
      <header class="header">
        <h2>Expense Tracker </h2>
        <h3> Dashboard </h3>
      </header>
     </div>

<div class="body-graphs">
  <div class="charts-row">
    <p class="text">Overall All Time Expenses Split By Category</p>
    <BarChart></BarChart>
  </div>

   <div class="charts-row">
    <p class="text">Expenses Split By Category Over Time</p>
    <LineChart></LineChart>
  </div>

</div>

<div class="body-graphs-two">
<div class="charts-row">
    <p class="text">Popular Transactions</p>
    <BarChartTwo></BarChartTwo>
  </div>

     <div class="charts-row">
    <p class="text">Income vs Expenses </p>
    <LineChartTwo></LineChartTwo>
  </div>



</div>

    

    
    
   
  </div>
</template>



<script>
import { LineController } from 'chart.js';
import BarChart from './BarChart.vue';
import LineChart from './LineChart.vue';
import BarChartTwo from './BarChartTwo.vue';
import LineChartTwo from './LineChartTwo.vue';

export default {
  components: {
    BarChart,
    LineChart,
    BarChartTwo,
    LineChartTwo
  }
};



</script>



<style >
h2 {
  font-weight: 500;
  font-size: 2.6rem;
  text-align: Left;
  font-family:Verdana, Geneva, Tahoma, sans-serif;
  color: #ffffff;
}
h3 {
  font-weight: 500;
  font-size: 1.5rem;
  text-align: left;
  font-family:Verdana, Geneva, Tahoma, sans-serif;
  color: #ffffff;
}
.nav-bar{
  text-align: Left;
  color: #ffffff;

}
.nav-link{
  gap: 2rem;
  padding: 0.5rem;
  color: #ffffff;
  font-family: Verdana, Geneva, Tahoma, sans-serif;
 

}
.main{
  background-color: rgb(52, 59, 59);

}
body{
  background-color: rgb(52, 59, 59);

}
.text {
  color: #ffffff;
  font-family: Verdana, Geneva, Tahoma, sans-serif;
  margin-bottom: 1rem;
  text-align: center;  /* centered titles */
  width: 100%;
}

.charts-row {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  align-items: center; /* center title + chart */
  width: 100%;
  flex: 1 1 45%;
  max-width: 600px;
  padding-left: 5rem;
}

.body-graphs {
  display: flex;
  gap: 1rem;
  align-items: flex-start;
  justify-content: center;
  background-color: rgb(52, 59, 59); /* optional for consistent bg */
}
.body-graphs-two {
  display: flex;
  gap: 1rem;
  align-items: flex-start;
  justify-content: center;
  background-color: rgb(52, 59, 59); /* optional for consistent bg */
}




</style>
