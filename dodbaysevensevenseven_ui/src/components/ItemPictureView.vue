<template> 


    <div>
        <div class="row card-container">
            <div class="col item-card" v-for="item in items" :key="item.itemId">
                <div class="item-info">
                
                         <div class="item-image">
                            <img :src="require('@/assets/a01.png')" alt="Item image" class="item-img" />
                        </div>

        		<div class="item-name"><a :href="'#item/' +  item.itemId"  target="_blank" class="item-link">{{ item.name }}</a></div>
		  	        		<div class="item-detail">{{ item.description }}</div>
	        		<div class="item-detail">{{ item.price }}</div>
	  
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
        items: Array,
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

.item-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.item-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.item-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.item-info {
    margin-top: 0px;
}

.item-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.item-details p {
    margin-top: 0px;
    text-align: left;
}

.item-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.item-image {
	height: 200px;

}

.item-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
