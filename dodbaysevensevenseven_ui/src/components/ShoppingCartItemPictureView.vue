<template> 


    <div>
        <div class="row card-container">
            <div class="col shoppingCartItem-card" v-for="shoppingCartItem in shoppingCartItems" :key="shoppingCartItem.shoppingCartItemId">
                <div class="shoppingCartItem-info">
                
                         <div class="shoppingCartItem-image">
                            <img :src="require('@/assets/a01.png')" alt="ShoppingCartItem image" class="shoppingCartItem-img" />
                        </div>

        		<div class="shoppingCartItem-name"><a :href="'#shoppingCartItem/' +  shoppingCartItem.shoppingCartItemId"  target="_blank" class="shoppingCartItem-link">{{ shoppingCartItem.quantity }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        shoppingCartItems: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.shoppingCartItem-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.shoppingCartItem-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.shoppingCartItem-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.shoppingCartItem-info {
    margin-top: 0px;
}

.shoppingCartItem-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.shoppingCartItem-details p {
    margin-top: 0px;
    text-align: left;
}

.shoppingCartItem-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.shoppingCartItem-image {
	height: 200px;

}

.shoppingCartItem-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
