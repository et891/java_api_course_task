package testCases;

import clients.BookerClient;
import org.testng.annotations.Test;
import utils.BaseTest;
import utils.TestDataGenerator;

public class BookingPatchTest extends BaseTest {
    private final BookerClient bookerClient = new BookerClient();

    @Test(description = "Create booking, PUT, PATCH and verify the saved booking")
    public void patchExistingBooking() {
        String token = bookerClient.createToken();
        int bookingId = bookerClient.createBooking(TestDataGenerator.booking());

        bookerClient.updateBooking(bookingId, token, TestDataGenerator.booking());
        bookerClient.patchBooking(bookingId, token, TestDataGenerator.patch());
        bookerClient.getAfterPatch(bookingId);

        System.out.println("PATCH verified for booking ID: " + bookingId);
    }
}
