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

    private AuctionManager() {}

    public static AuctionManager getInstance() {
        return null;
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
        return newAuction;
    }

    public Auction getAuctionById(Long id) {
        return activeAuction.get(id);
    }

    public void placeBid(User user, Long auctionId, double amount) {}
}
