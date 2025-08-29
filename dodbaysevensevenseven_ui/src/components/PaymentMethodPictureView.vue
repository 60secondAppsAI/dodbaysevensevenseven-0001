<template> 


    <div>
        <div class="row card-container">
            <div class="col paymentMethod-card" v-for="paymentMethod in paymentMethods" :key="paymentMethod.paymentMethodId">
                <div class="paymentMethod-info">
                
                         <div class="paymentMethod-image">
                            <img :src="require('@/assets/a01.png')" alt="PaymentMethod image" class="paymentMethod-img" />
                        </div>

        		<div class="paymentMethod-name"><a :href="'#paymentMethod/' +  paymentMethod.paymentMethodId"  target="_blank" class="paymentMethod-link">{{ paymentMethod.cardNumber }}</a></div>
		  	        		<div class="paymentMethod-detail">{{ paymentMethod.cardExpiry }}</div>
	  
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
        paymentMethods: Array,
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

.paymentMethod-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.paymentMethod-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.paymentMethod-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.paymentMethod-info {
    margin-top: 0px;
}

.paymentMethod-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.paymentMethod-details p {
    margin-top: 0px;
    text-align: left;
}

.paymentMethod-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.paymentMethod-image {
	height: 200px;

}

.paymentMethod-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
