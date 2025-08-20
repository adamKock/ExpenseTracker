<template>
  <div id="app">
    <router-view></router-view>
  </div>
</template>



<script>
import { RouterLink, RouterView } from 'vue-router'
import HomePage from './components/HomePage.vue'
import AddExpense from './views/AddExpense.vue';


export default {
  name: 'App',
  components: {
    AddExpense,
    HomePage
    
  },
}
</script>


]
