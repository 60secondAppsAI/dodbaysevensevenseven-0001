import http from "../http-common"; 

class ShippingAddressService {
  getAllShippingAddresss(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/shippingAddress/shippingAddresss`, searchDTO);
  }
 

  get(shippingAddressId) {
    return this.getRequest(`/shippingAddress/${shippingAddressId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/shippingAddress?field=${matchData}`, null);
  }

  addShippingAddress(data) {
    return http.post("/shippingAddress/addShippingAddress", data);
  }

  update(data) {
  	return http.post("/shippingAddress/updateShippingAddress", data);
  }
  
  uploadImage(data,shippingAddressId) {
  	return http.postForm("/shippingAddress/uploadImage/"+shippingAddressId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new ShippingAddressService();
