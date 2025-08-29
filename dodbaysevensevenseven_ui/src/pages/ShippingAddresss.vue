<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <shippingAddress-table
            v-if="shippingAddresss && shippingAddresss.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:shippingAddresss="shippingAddresss"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-shipping-addresss="getAllShippingAddresss"
             >

            </shippingAddress-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import ShippingAddressTable from "@/components/ShippingAddressTable";
import ShippingAddressService from "../services/ShippingAddressService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    ShippingAddressTable,
  },
  data() {
    return {
      shippingAddresss: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllShippingAddresss(sortBy='shippingAddressId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await ShippingAddressService.getAllShippingAddresss(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.shippingAddresss.length) {
					this.shippingAddresss = response.data.shippingAddresss;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching shippingAddresss:", error);
        }
        
      } catch (error) {
        console.error("Error fetching shippingAddress details:", error);
      }
    },
  },
  mounted() {
    this.getAllShippingAddresss();
  },
  created() {
    this.$root.$on('searchQueryForShippingAddresssChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllShippingAddresss();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllShippingAddresss('shippingAddressId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
