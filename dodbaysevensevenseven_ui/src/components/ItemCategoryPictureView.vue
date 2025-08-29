<template> 


    <div>
        <div class="row card-container">
            <div class="col itemCategory-card" v-for="itemCategory in itemCategorys" :key="itemCategory.itemCategoryId">
                <div class="itemCategory-info">
                
                         <div class="itemCategory-image">
                            <img :src="require('@/assets/a01.png')" alt="ItemCategory image" class="itemCategory-img" />
                        </div>

  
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
        itemCategorys: Array,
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

.itemCategory-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.itemCategory-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.itemCategory-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.itemCategory-info {
    margin-top: 0px;
}

.itemCategory-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.itemCategory-details p {
    margin-top: 0px;
    text-align: left;
}

.itemCategory-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.itemCategory-image {
	height: 200px;

}

.itemCategory-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
