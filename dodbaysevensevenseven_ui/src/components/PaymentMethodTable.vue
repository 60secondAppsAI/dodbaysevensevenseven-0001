
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Payment Methods</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalPaymentMethods = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalPaymentMethods">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add PaymentMethod</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="PaymentMethodId" type="text" placeholder="Enter PaymentMethodId" v-model="paymentMethodToAdd.paymentMethodId"></base-input>
  <base-input label="CardNumber" type="text" placeholder="Enter CardNumber" v-model="paymentMethodToAdd.cardNumber"></base-input>
  <base-input label="CardExpiry" type="text" placeholder="Enter CardExpiry" v-model="paymentMethodToAdd.cardExpiry"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">PaymentMethods</span>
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
            <a-table :columns="columnsBound" :data-source="paymentMethods" :row-key="record => record.PaymentMethodId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="paymentMethodId" slot-scope="dataIndex">
	              	<router-link  :to="`/paymentMethod/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <PaymentMethodPictureView :paymentMethods="paymentMethods" />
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
import PaymentMethodService from "../services/PaymentMethodService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import PaymentMethodPictureView from './PaymentMethodPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const paymentMethodsColumns = [
  "paymentMethodId",
  "paymentMethodId"
]

export default {
  props: {
    paymentMethods: {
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
    PaymentMethodPictureView
  },

  data() {
    return {
      modalPaymentMethods: false,
        isTableView: false,

      columns: [
        {
          title: 'Payment Method Id',
		dataIndex: 'paymentMethodId',
          visible: true,
          scopedSlots: { customRender: 'paymentMethodId' },
          sorter: true
          //sorter: (a, b) => a.paymentMethodId - b.paymentMethodId,
          //sorter: (a, b) => a.paymentMethodId.localeCompare(b.paymentMethodId),
        },
        {
          title: 'Card Number',
		dataIndex: 'cardNumber',
          visible: true,
          scopedSlots: { customRender: 'cardNumber' },
          sorter: true
          //sorter: (a, b) => a.cardNumber - b.cardNumber,
          //sorter: (a, b) => a.cardNumber.localeCompare(b.cardNumber),
        },
        {
          title: 'Card Expiry',
		dataIndex: 'cardExpiry',
          visible: true,
          scopedSlots: { customRender: 'cardExpiry' },
          sorter: true
          //sorter: (a, b) => a.cardExpiry - b.cardExpiry,
          //sorter: (a, b) => a.cardExpiry.localeCompare(b.cardExpiry),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} paymentMethods`,
			},

			paymentMethods: [],
			paymentMethodToAdd: {},

			paymentMethodsTable: {
				columns: [...paymentMethodsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'paymentMethodId',           // Column to sort by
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
			this.$root.$emit('searchQueryForPaymentMethodsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderPaymentMethodsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let paymentMethodsTableData = [];
			for (let i = 0; i < this.paymentMethods.length; i++) {
				paymentMethodsTableData.push({
					id: i,
					paymentMethodId: this.paymentMethods[i].paymentMethodId,
					paymentMethodId: this.paymentMethods[i].paymentMethodId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-payment-methods', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalPaymentMethods = false;
	
	      const currentDate = new Date().getTime();
	      this.paymentMethodToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.paymentMethodToAdd);
	      console.log(jsonData);
	      
	      const res = await PaymentMethodService.addPaymentMethod(jsonData);
	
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
	    this.renderPaymentMethodsTable();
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

.paymentMethod-link {
	color: #11ba81;
}

</style>
