package manager;

import model.Auction;
import model.User;
import model.BidTransaction;
import java.util.HashMap;
import java.util.Map;

public class AuctionManager {
    private static AuctionManager instance;

    private Map<Long, Auction> activeAuction;

    private User currentUser;

    private AuctionManager() {
        activeAuction = new HashMap<>();
    }

    public static AuctionManager getInstance() {
        if (instance == null) {
            instance == new AuctionManager();
        }
        return instance;
    }

    //GETTER & SETTER
    public User getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(User user) {
        this.currentUser = currentUser;
    }

    public Map<Long, Auction> getActiveAuction() {
        return activeAuction;
    }

    public Auction createAuction(Auction newAuction) {
        activeAuctions.put(newAuction.getId(), newAuction);
        System.out.println("Hệ thống đã ghi nhận phiên đấu giá mới");
        return newAuction;
    }

    public Auction getAuctionById(Long id) {
        return activeAuction.get(id);
    }

    public void placeBid(User user, Long auctionId, double amount) {
        Auction targetAuction = getAuctionById(auctionId);

        if (targetAuction != null) {
            BidTransaction newBid = new BidTransaction(user, amount);
            targetAuction.addBid(newBid);
            System.out.println("Yêu cầu đặt giá đã được gửi xuống Auction.");
        } else {
            System.out.println("Không timf thấy phiên đấu giá hợp lệ.");
        }
    }
}
