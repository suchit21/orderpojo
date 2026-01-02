package order;

public class orderpojo {
       
	
		private int orderId;
        private String userName;
        private String foodItem;
        private int price;
        private int qauntity;
        private String deliveryAddress;
        public orderpojo(int orderId, String userName, String foodItem, int price, int qauntity, String deliveryAddress) {
    		super();
    		this.orderId = orderId;
    		this.userName = userName;
    		this.foodItem = foodItem;
    		this.price = price;
    		this.qauntity = qauntity;
    		this.deliveryAddress = deliveryAddress;}
	
		public int getOrderId() {
			return orderId;
		}
		public void setOrderId(int orderId) {
			this.orderId = orderId;
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
		public String getFoodItem() {
			return foodItem;
		}
		public void setFoodItem(String foodItem) {
			this.foodItem = foodItem;
		}
		public int getPrice() {
			return price;
		}
		public void setPrice(int price) {
			this.price = price;
		}
		public int getQauntity() {
			return qauntity;
		}
		public void setQauntity(int qauntity) {
			this.qauntity = qauntity;
		}
		public String getDeliveryAddress() {
			return deliveryAddress;
		}
		public void setDeliveryAddress(String deliveryAddress) {
			this.deliveryAddress = deliveryAddress;
		}
		@Override
		public String toString() {
			return "orderpojo [orderId=" + orderId + ", userName=" + userName + ", foodItem=" + foodItem + ", price="
					+ price + ", qauntity=" + qauntity + ", deliveryAddress=" + deliveryAddress + "]";
		}

}
