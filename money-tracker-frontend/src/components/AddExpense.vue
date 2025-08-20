<template>
   <nav class="nav-bar">
      <router-link to="/" class="nav-link">Home</router-link>
      <router-link to="/AddExpense" class="nav-link">Add Expense</router-link>
     </nav>

      <div class="main">
      <header class="header">
        <h2>Expense Tracker </h2>
        <h3> Add Expense Form </h3>
      </header>
     </div>

     <form class="expense-form" @submit.prevent="submit" id="myForm">
      <label class="expense" required> Select a Category </label><br></br>
      <select class="expense-select" v-model="category">
        <option value="Gym">Gym</option>
        <option value="Hair">Hair</option>
        <option value="Golf">Golf</option>
        <option value="Clothes">Clothes</option>
        <option value="Eating-Drinking-Out">Eating and Drinking Out</option>
        <option value="Food">Food Shopping</option>
        <option value="Bills">Bills</option>
        <option value="Skincare">Skincare</option>
        <option value="Travel">Travel</option>
      </select><br>
      <label class="expense-select">Date</label><br></br>
      <input type="date" required class="expense-select" v-model="date"></input><br></br>

      <label class="expense-select"> Amount ££</label><br></br>
      <input type="number" min="0.00" required class="expense-select" v-model="amount"></input><br></br>

      <button @click.prevent="submit" class="submit":disabled="!isFormValid">Submit Expense</button>


     </form>

  
</template>


<script>
import { computed } from 'vue';


export default {
  components: {
  
  },
  data(){
  return {
      category: '',
      date: '',
      amount: null,
      id:null
  }

},
computed:{
  isFormValid(){
    return this.category && this.date && this.amount !==null && this.amount>0; 

  }
},

  methods:{

    async resetForm(){
      this.category= '',
      this.date= '',
      this.amount= null
    },

 async getAllExpenses() {
  const response = await fetch('http://localhost:8080/expense/getAllExpenses');
  const expenses = await response.json();
  let total = expenses.length;
  return total; // Directly returns the count
},

async assignIdValue(){
  let total = await this.getAllExpenses();
  this.id=total+1;
  console.log("New ID:", this.id);
},
  
    

    async submit(){
      await this.assignIdValue();
       const expenseData ={
        category: this.category,
        date: this.date,
        amount: Number(this.amount),
        id: this.id,
       };
       fetch('http://localhost:8080/expense/create', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify(expenseData)
})
.then(res => {
  if (!res.ok) {
    console.log("Problem: It's broken");
    return;
  }
  return res.json(); 
})
.then(data => {
  console.log('Success Data Sent', data);
  this.resetForm(); 
  
})
.catch(error => {
  console.log(error);
});

  

    }

    
  
},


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
.nav-link{
  gap: 2rem;
  padding: 0.5rem;
  color: #ffffff;
  font-family: Verdana, Geneva, Tahoma, sans-serif;
 

}
.expense-form{
  color: #ffffff;
  font-family: Verdana, Geneva, Tahoma, sans-serif;
  padding: 12px 20px;
  margin-top: 1rem;
  margin-bottom: 1rem;
  border-radius: 10px


}
.expense{
  font-family: Verdana, Geneva, Tahoma, sans-serif;
  margin-bottom: 1rem;
  font-size: 20px;
  width: 50px;
 
  
   
}
.expense-select{  
  margin-bottom: 1rem;
  font-size: 18px;
  width: 500px;
  background-color:rgba(114, 114, 115, 0.057);
  color: #ffffff;
  border-radius: 10px

}
.expense-select option {
  background-color: #333;  /* dark background */
  color: #fff;   
}
.submit{
     border-radius: 10px;
     background-color: aliceblue;

}




</style>
