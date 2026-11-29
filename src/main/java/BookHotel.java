public class BookHotel {
  private int noOfRooms;
  private int priceByRoomType;
  private String guestName;
  private int age;
  private String contactNumber;
  private String hotelName;
  private String roomType;
  private String gender;
  private int daysOfStay;

    public BookHotel(int noOfRooms, int priceByRoomType, String guestName, int age, String contactNumber, String hotelName, String roomType, String gender, int daysOfStay) {
        this.noOfRooms = noOfRooms;
        this.priceByRoomType = priceByRoomType;
        this.guestName = guestName;
        this.age = age;
        this.contactNumber = contactNumber;
        this.hotelName = hotelName;
        this.roomType = roomType;
        this.gender = gender;
        this.daysOfStay = daysOfStay;
    }

    public int getNoOfRooms() {
        return noOfRooms;
    }

    public int getPriceByRoomType() {
        return priceByRoomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getAge() {
        return age;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getHotelName() {
        return hotelName;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getGender() {
        return gender;
    }

    public int getDaysOfStay() {
        return daysOfStay;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setDaysOfStay(int daysOfStay) {
        this.daysOfStay = daysOfStay;
    }

    public void setNoOfRooms(int noOfRooms) {
        this.noOfRooms = noOfRooms;
    }

    @Override
    public String toString() {
        return "BookHotel{" +
                "noOfRooms=" + noOfRooms +
                ", priceByRoomType=" + priceByRoomType +
                ", guestName='" + guestName + '\'' +
                ", age=" + age +
                ", contactNumber='" + contactNumber + '\'' +
                ", hotelName='" + hotelName + '\'' +
                ", roomType='" + roomType + '\'' +
                ", gender='" + gender + '\'' +
                ", daysOfStay=" + daysOfStay +
                '}';
    }
}
