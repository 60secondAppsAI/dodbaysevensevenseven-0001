<template> 


    <div>
        <div class="row card-container">
            <div class="col shippingAddress-card" v-for="shippingAddress in shippingAddresss" :key="shippingAddress.shippingAddressId">
                <div class="shippingAddress-info">
                
                         <div class="shippingAddress-image">
                            <img :src="require('@/assets/a01.png')" alt="ShippingAddress image" class="shippingAddress-img" />
                        </div>

        		<div class="shippingAddress-name"><a :href="'#shippingAddress/' +  shippingAddress.shippingAddressId"  target="_blank" class="shippingAddress-link">{{ shippingAddress.addressLine1 }}</a></div>
		  	        		<div class="shippingAddress-detail">{{ shippingAddress.addressLine2 }}</div>
	        		<div class="shippingAddress-detail">{{ shippingAddress.city }}</div>
	        		<div class="shippingAddress-detail">{{ shippingAddress.postalCode }}</div>
	        		<div class="shippingAddress-detail">{{ shippingAddress.country }}</div>
	  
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
        shippingAddresss: Array,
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

.shippingAddress-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.shippingAddress-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.shippingAddress-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.shippingAddress-info {
    margin-top: 0px;
}

.shippingAddress-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.shippingAddress-details p {
    margin-top: 0px;
    text-align: left;
}

.shippingAddress-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.shippingAddress-image {
	height: 200px;

}

.shippingAddress-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
