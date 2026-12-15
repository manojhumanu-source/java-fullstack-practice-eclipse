package constructor_chaining;


	

	class Hotel {
	    Hotel() {
	        System.out.println("gangadhar hotel rooms");
	    }
	}

	class Hotel_Room_Booking extends Hotel {
	    String roomType;
	    String payment;

	    Hotel_Room_Booking() {
	        this("AC");
	        System.out.println("Room booking completed");
	    }

	    Hotel_Room_Booking(String roomType) {
	        this(roomType, "CASH");
	        System.out.println("Room  selected");
	    }

	    Hotel_Room_Booking(String roomType, String payment) {
	        super();
	        this.roomType = roomType;
	        this.payment = payment;
	    }

	    public static void main(String[] args) {
	    	Hotel_Room_Booking r = new Hotel_Room_Booking();
	        System.out.println(r.roomType + " " + r.payment);

	       

	        Hotel_Room_Booking r1 = new Hotel_Room_Booking("NON A-C");
	        System.out.println(r1.roomType + " " + r1.payment);
	    }
	}

