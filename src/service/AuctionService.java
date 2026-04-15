package service;

import model.Auction;
import model.AutoBidConfig;
import model.BidTransaction;
import model.User;
import Enum.AuctionStatus;

import java.time.LocalDateTime;

public class AuctionService {


    public boolean placeBid(Auction auction, User bidder, double amount) {

        LocalDateTime now = LocalDateTime.now();

        if (now.isBefore(auction.getStartTime())) {
            System.out.println(" Auction chưa bắt đầu!");
            return false;
        }


        if (now.isAfter(auction.getEndTime())) {
            System.out.println(" Auction đã kết thúc!");
            return false;
        }

        if (auction.getStatus() != AuctionStatus.OPEN) {

            System.out.println("Auction không cho phép bid!");
            return false;
        }


        if (amount <= auction.getCurrentPrice()) {
            System.out.println(" Giá phải cao hơn giá hiện tại!");
            return false;
        }

        BidTransaction bid = new BidTransaction(bidder, amount, false);

        auction.addBid(bid);
        handleAutoBid(auction);
        System.out.println(" Bid thành công!");
        return true;
    }


    public void startAuction(Auction auction) {
        auction.setStatus(AuctionStatus.OPEN);
    }


    public void finishAuction(Auction auction) {
        auction.setStatus(AuctionStatus.CLOSED);
    }


    public void cancelAuction(Auction auction) {
        auction.setStatus(AuctionStatus.CANCELLED);
    }
    private void handleAutoBid(Auction auction) {

        boolean updated;

        do {
            updated = false;

            for (AutoBidConfig config : auction.getAutoBidConfigs()) {

                if (!config.isActive()) continue;

                if (config.getBidder().equals(auction.getHighestBidder())) continue;

                double nextPrice = auction.getCurrentPrice() + config.getIncrement();

                if (nextPrice <= config.getMaxPrice()) {

                    BidTransaction bid = new BidTransaction(config.getBidder(), nextPrice, true);

                    auction.addBid(bid);
                    updated = true;
                }
            }

        } while (updated);
    }

}