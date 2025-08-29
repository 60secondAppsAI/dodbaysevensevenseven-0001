
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Shipping Addresss</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalShippingAddresss = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalShippingAddresss">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add ShippingAddress</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ShippingAddressId" type="text" placeholder="Enter ShippingAddressId" v-model="shippingAddressToAdd.shippingAddressId"></base-input>
  <base-input label="AddressLine1" type="text" placeholder="Enter AddressLine1" v-model="shippingAddressToAdd.addressLine1"></base-input>
  <base-input label="AddressLine2" type="text" placeholder="Enter AddressLine2" v-model="shippingAddressToAdd.addressLine2"></base-input>
  <base-input label="City" type="text" placeholder="Enter City" v-model="shippingAddressToAdd.city"></base-input>
  <base-input label="PostalCode" type="text" placeholder="Enter PostalCode" v-model="shippingAddressToAdd.postalCode"></base-input>
  <base-input label="Country" type="text" placeholder="Enter Country" v-model="shippingAddressToAdd.country"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">ShippingAddresss</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="shippingAddresss" :row-key="record => record.ShippingAddressId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="shippingAddressId" slot-scope="dataIndex">
	              	<router-link  :to="`/shippingAddress/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <ShippingAddressPictureView :shippingAddresss="shippingAddresss" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import ShippingAddressService from "../services/ShippingAddressService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ShippingAddressPictureView from './ShippingAddressPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const shippingAddresssColumns = [
  "shippingAddressId",
  "shippingAddressId"
]

export default {
  props: {
    shippingAddresss: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    ShippingAddressPictureView
  },

  data() {
    return {
      modalShippingAddresss: false,
        isTableView: false,

      columns: [
        {
          title: 'Shipping Address Id',
		dataIndex: 'shippingAddressId',
          visible: true,
          scopedSlots: { customRender: 'shippingAddressId' },
          sorter: true
          //sorter: (a, b) => a.shippingAddressId - b.shippingAddressId,
          //sorter: (a, b) => a.shippingAddressId.localeCompare(b.shippingAddressId),
        },
        {
          title: 'Address Line1',
		dataIndex: 'addressLine1',
          visible: true,
          scopedSlots: { customRender: 'addressLine1' },
          sorter: true
          //sorter: (a, b) => a.addressLine1 - b.addressLine1,
          //sorter: (a, b) => a.addressLine1.localeCompare(b.addressLine1),
        },
        {
          title: 'Address Line2',
		dataIndex: 'addressLine2',
          visible: true,
          scopedSlots: { customRender: 'addressLine2' },
          sorter: true
          //sorter: (a, b) => a.addressLine2 - b.addressLine2,
          //sorter: (a, b) => a.addressLine2.localeCompare(b.addressLine2),
        },
        {
          title: 'City',
		dataIndex: 'city',
          visible: true,
          scopedSlots: { customRender: 'city' },
          sorter: true
          //sorter: (a, b) => a.city - b.city,
          //sorter: (a, b) => a.city.localeCompare(b.city),
        },
        {
          title: 'Postal Code',
		dataIndex: 'postalCode',
          visible: true,
          scopedSlots: { customRender: 'postalCode' },
          sorter: true
          //sorter: (a, b) => a.postalCode - b.postalCode,
          //sorter: (a, b) => a.postalCode.localeCompare(b.postalCode),
        },
        {
          title: 'Country',
		dataIndex: 'country',
          visible: true,
          scopedSlots: { customRender: 'country' },
          sorter: true
          //sorter: (a, b) => a.country - b.country,
          //sorter: (a, b) => a.country.localeCompare(b.country),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} shippingAddresss`,
			},

			shippingAddresss: [],
			shippingAddressToAdd: {},

			shippingAddresssTable: {
				columns: [...shippingAddresssColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'shippingAddressId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForShippingAddresssChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderShippingAddresssTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let shippingAddresssTableData = [];
			for (let i = 0; i < this.shippingAddresss.length; i++) {
				shippingAddresssTableData.push({
					id: i,
					shippingAddressId: this.shippingAddresss[i].shippingAddressId,
					shippingAddressId: this.shippingAddresss[i].shippingAddressId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-shipping-addresss', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToItemDetail(id) {
	      this.$router.push({ name: 'ItemDetail', params: { itemId: id.toString() }})
	    },
	    routingToAuctionDetail(id) {
	      this.$router.push({ name: 'AuctionDetail', params: { auctionId: id.toString() }})
	    },
	    routingToBidDetail(id) {
	      this.$router.push({ name: 'BidDetail', params: { bidId: id.toString() }})
	    },
	    routingToShoppingCartDetail(id) {
	      this.$router.push({ name: 'ShoppingCartDetail', params: { shoppingCartId: id.toString() }})
	    },
	    routingToShoppingCartItemDetail(id) {
	      this.$router.push({ name: 'ShoppingCartItemDetail', params: { shoppingCartItemId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToCategoryDetail(id) {
	      this.$router.push({ name: 'CategoryDetail', params: { categoryId: id.toString() }})
	    },
	    routingToItemCategoryDetail(id) {
	      this.$router.push({ name: 'ItemCategoryDetail', params: { itemCategoryId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToWishlistItemDetail(id) {
	      this.$router.push({ name: 'WishlistItemDetail', params: { wishlistItemId: id.toString() }})
	    },
	    routingToPaymentMethodDetail(id) {
	      this.$router.push({ name: 'PaymentMethodDetail', params: { paymentMethodId: id.toString() }})
	    },
	    routingToShippingAddressDetail(id) {
	      this.$router.push({ name: 'ShippingAddressDetail', params: { shippingAddressId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToReportDetail(id) {
	      this.$router.push({ name: 'ReportDetail', params: { reportId: id.toString() }})
	    },
	    routingToAdvertisementDetail(id) {
	      this.$router.push({ name: 'AdvertisementDetail', params: { advertisementId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalShippingAddresss = false;
	
	      const currentDate = new Date().getTime();
	      this.shippingAddressToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.shippingAddressToAdd);
	      console.log(jsonData);
	      
	      const res = await ShippingAddressService.addShippingAddress(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderShippingAddresssTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.shippingAddress-link {
	color: #11ba81;
}

</style>
