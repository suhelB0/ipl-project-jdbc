import model.Delivery;
import model.Match;

import java.sql.*;
import java.util.*;

public class Main {
    public static final int MATCH_ID = 1;
    public static final int MATCH_SEASON = 2;
    public static final int MATCH_CITY = 3;
    public static final int MATCH_DATE = 4;
    public static final int MATCH_TEAM1 = 5;
    public static final int MATCH_TEAM2 = 6;
    public static final int MATCH_TOSS_WINNER = 7;
    public static final int MATCH_TOSS_DECISION = 8;
    public static final int MATCH_RESULT = 9;
    public static final int MATCH_DL_APPLIED = 10;
    public static final int MATCH_WINNER = 11;
    public static final int MATCH_WIN_BY_RUNS = 12;
    public static final int MATCH_WIN_BY_WICKETS = 13;
    public static final int MATCH_PLAYER_OF_MATCH = 14;
    public static final int MATCH_VENUE = 15;
    public static final int MATCH_UMPIRE1 = 16;
    public static final int MATCH_UMPIRE2 = 17;
    public static final int MATCH_UMPIRE3 = 18;

    public static final int DELIVERY_MATCH_ID = 1;
    public static final int DELIVERY_INNING = 2;
    public static final int DELIVERY_BATTING_TEAM = 3;
    public static final int DELIVERY_BOWLING_TEAM = 4;
    public static final int DELIVERY_OVER = 5;
    public static final int DELIVERY_BALL = 6;
    public static final int DELIVERY_BATSMAN = 7;
    public static final int DELIVERY_NON_STRIKER = 8;
    public static final int DELIVERY_BOWLER = 9;
    public static final int DELIVERY_IS_SUPER_OVER = 10;
    public static final int DELIVERY_WIDE_RUNS = 11;
    public static final int DELIVERY_BYE_RUNS = 12;
    public static final int DELIVERY_LEGBY_RUNS = 13;
    public static final int DELIVERY_NOBALL_RUNS = 14;
    public static final int DELIVERY_PENALTY_RUNS = 15;
    public static final int DELIVERY_BATSMAN_RUNS = 16;
    public static final int DELIVERY_EXTRA_RUNS = 17;
    public static final int DELIVERY_TOTAL_RUNS = 18;
    public static final int DELIVERY_PLAYER_DISMISSED = 19;
    public static final int DELIVERY_DISMISSAL_KIND = 20;
    public static final int DELIVERY_FIELDER = 21;

    public static final String URL = "jdbc:postgresql://localhost/ipl";
    public static final String USERNAME = "ipluser";
    public static final String PASSWORD = "ipluser";

    public static void main(String[] args) {
        List<Match> matches = new ArrayList<>();
        List<Delivery> deliveries = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            matches = fetchMatchesDataFromDatabase(connection);
            deliveries = fetchDeliveriesDataFromDatabase(connection);
        } catch (SQLException e) {
            System.out.println("Connection not established " + e.getMessage());
        }

        findNumberOfMatchesPlayedPerYear(matches);
        findNumberOfMatchesWonPerTeamAllOverYear(matches);
        findExtraRunsConcededPerTeamInYear2016(matches, deliveries);
        findTopEconomicalBowlersInYear2015(matches, deliveries);
        findTopRunsScorerInYear2016(matches, deliveries);
        findHighestStrikeRateAgainstMIIn2015ByTeam(matches, deliveries);
        findHighestStrikeRateAgainstMIByTeamByVenue(matches, deliveries);
    }

    private static List<Delivery> fetchDeliveriesDataFromDatabase(Connection connection) throws SQLException {
        List<Delivery> deliveries = new ArrayList<>();

        String query = "SELECT * FROM deliveries";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        while (resultSet.next()) {
            Delivery delivery = new Delivery();

            delivery.setMatchId(resultSet.getInt(DELIVERY_MATCH_ID));
            delivery.setInnings(resultSet.getInt(DELIVERY_INNING));
            delivery.setBattingTeam(resultSet.getString(DELIVERY_BATTING_TEAM));
            delivery.setBowlingTeam(resultSet.getString(DELIVERY_BOWLING_TEAM));
            delivery.setOver(resultSet.getInt(DELIVERY_OVER));
            delivery.setBall(resultSet.getInt(DELIVERY_BALL));
            delivery.setBatsman(resultSet.getString(DELIVERY_BATSMAN));
            delivery.setNonStriker(resultSet.getString(DELIVERY_NON_STRIKER));
            delivery.setBowler(resultSet.getString(DELIVERY_BOWLER));
            delivery.setIsSuperOver(resultSet.getInt(DELIVERY_IS_SUPER_OVER));
            delivery.setWideRuns(resultSet.getInt(DELIVERY_WIDE_RUNS));
            delivery.setByeRuns(resultSet.getInt(DELIVERY_BYE_RUNS));
            delivery.setLegbyRuns(resultSet.getInt(DELIVERY_LEGBY_RUNS));
            delivery.setNoballRuns(resultSet.getInt(DELIVERY_NOBALL_RUNS));
            delivery.setPenaltyRuns(resultSet.getInt(DELIVERY_PENALTY_RUNS));
            delivery.setBatsmanRuns(resultSet.getInt(DELIVERY_BATSMAN_RUNS));
            delivery.setExtraRuns(resultSet.getInt(DELIVERY_EXTRA_RUNS));
            delivery.setTotalRuns(resultSet.getInt(DELIVERY_TOTAL_RUNS));
            delivery.setPlayerDismissed(resultSet.getString(DELIVERY_PLAYER_DISMISSED));
            delivery.setDimissalKind(resultSet.getString(DELIVERY_DISMISSAL_KIND));
            delivery.setFielder(resultSet.getString(DELIVERY_FIELDER));

            deliveries.add(delivery);
        }

        return deliveries;
    }

    private static List<Match> fetchMatchesDataFromDatabase(Connection connection) throws SQLException {
        System.out.println("Connection established");
        List<Match> matches = new ArrayList<>();

        String query = "SELECT * FROM matches";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        while (resultSet.next()) {
            Match match = new Match();
            match.setId(resultSet.getInt(MATCH_ID));
            match.setSeason(resultSet.getInt(MATCH_SEASON));
            match.setCity(resultSet.getString(MATCH_CITY));
            match.setDate(resultSet.getString(MATCH_DATE));
            match.setTeam1(resultSet.getString(MATCH_TEAM1));
            match.setTeam2(resultSet.getString(MATCH_TEAM2));
            match.setTossWinner(resultSet.getString(MATCH_TOSS_WINNER));
            match.setTossDecision(resultSet.getString(MATCH_TOSS_DECISION));
            match.setResult(resultSet.getString(MATCH_RESULT));
            match.setDlApplied(resultSet.getInt(MATCH_DL_APPLIED));
            match.setWinner(resultSet.getString(MATCH_WINNER));
            match.setWinByRuns(resultSet.getInt(MATCH_WIN_BY_RUNS));
            match.setWinByWickets(resultSet.getInt(MATCH_WIN_BY_WICKETS));
            match.setPlayerOfTheMatch(resultSet.getString(MATCH_PLAYER_OF_MATCH));
            match.setVenue(resultSet.getString(MATCH_VENUE));
            match.setUmpire1(resultSet.getString(MATCH_UMPIRE1));
            match.setUmpire2(resultSet.getString(MATCH_UMPIRE2));
            match.setUmpire3(resultSet.getString(MATCH_UMPIRE3));
            matches.add(match);
        }
        return matches;
    }

    private static void findNumberOfMatchesPlayedPerYear(List<Match> matches) {
        if (matches.isEmpty()) {
            System.out.println("No matches data available");
            return;
        }

        Map<Integer, Integer> numberOfMatchesPlayedPerYear = new TreeMap<>();
        for (Match match : matches) {
            int season = match.getSeason();
            numberOfMatchesPlayedPerYear.put(season, numberOfMatchesPlayedPerYear.getOrDefault(season, 0) + 1);
        }

        System.out.println(numberOfMatchesPlayedPerYear);
    }

    private static void findNumberOfMatchesWonPerTeamAllOverYear(List<Match> matches) {
        if (matches.isEmpty()) {
            System.out.println("No matches data available");
            return;
        }

        Map<String, Integer> numberOfMatchesWonPerTeamAllOverYear = new HashMap<>();
        for (Match match : matches) {
            String winnerTeam = match.getWinner();
            if (winnerTeam != null)
                numberOfMatchesWonPerTeamAllOverYear.put(winnerTeam, numberOfMatchesWonPerTeamAllOverYear.getOrDefault(winnerTeam, 0) + 1);
        }

        System.out.println(numberOfMatchesWonPerTeamAllOverYear);
    }

    private static void findExtraRunsConcededPerTeamInYear2016(List<Match> matches, List<Delivery> deliveries) {
        if (matches.isEmpty() || deliveries.isEmpty()) {
            System.out.println("Data is not available");
            return;
        }

        Set<Integer> matchIds2016 = new HashSet<>();
        for (Match match : matches) {
            int id = match.getId();
            int season = match.getSeason();
            if (season == 2016) {
                matchIds2016.add(id);
            }
        }

        Map<String, Integer> extraRunsConcededPerTeamInYear2016 = new HashMap<>();
        for (Delivery delivery : deliveries) {
            int id = delivery.getMatchId();
            if (matchIds2016.contains(id)) {
                String bowlingTeam = delivery.getBowlingTeam();
                int extraRuns = delivery.getExtraRuns();

                extraRunsConcededPerTeamInYear2016.put(bowlingTeam, extraRunsConcededPerTeamInYear2016.getOrDefault(bowlingTeam, 0) + extraRuns);
            }
        }

        System.out.println(extraRunsConcededPerTeamInYear2016);
    }

    private static void findTopEconomicalBowlersInYear2015(List<Match> matches, List<Delivery> deliveries) {
        if (matches.isEmpty() || deliveries.isEmpty()) {
            System.out.println("Data is not available");
            return;
        }

        Set<Integer> matchIds2015 = new HashSet<>();
        for (Match match : matches) {
            int matchId = match.getId();
            int season = match.getSeason();
            if (season == 2015) {
                matchIds2015.add(matchId);
            }
        }

        Map<String, Integer> runsConcededByBowler = new HashMap<>();
        Map<String, Integer> validDeliveriesByBowler = new HashMap<>();

        for (Delivery delivery : deliveries) {
            int matchId = delivery.getMatchId();

            if (matchIds2015.contains(matchId)) {
                String bowler = delivery.getBowler();
                int runConceded = delivery.getBatsmanRuns() + delivery.getWideRuns() + delivery.getNoballRuns();

                runsConcededByBowler.put(bowler, runsConcededByBowler.getOrDefault(bowler, 0) + runConceded);

                if (delivery.getWideRuns() == 0 && delivery.getNoballRuns() == 0)
                    validDeliveriesByBowler.put(bowler, validDeliveriesByBowler.getOrDefault(bowler, 0) + 1);
            }
        }

        Map<String, Double> economyRateByBowler = new HashMap<>();

        for (String bowler : validDeliveriesByBowler.keySet()) {
            int totalRuns = runsConcededByBowler.get(bowler);
            int totalBalls = validDeliveriesByBowler.get(bowler);

            double economyRate = (totalRuns * 6.0) / totalBalls;

            economyRateByBowler.put(bowler, economyRate);
        }

        List<Map.Entry<String, Double>> bowlersSortedByEconomy = new ArrayList<>(economyRateByBowler.entrySet());
        bowlersSortedByEconomy.sort((e1, e2) -> e1.getValue().compareTo(e2.getValue()));

        System.out.println("Top Economical bowlers");
        int count = 0;
        for (Map.Entry<String, Double> bowlerEconomyEntry : bowlersSortedByEconomy) {
            if (count == 10)
                break;
            System.out.println(bowlerEconomyEntry.getKey() + " : " + bowlerEconomyEntry.getValue());
            count++;
        }
    }

    private static void findTopRunsScorerInYear2016(List<Match> matches, List<Delivery> deliveries) {
        if (matches.isEmpty() || deliveries.isEmpty()) {
            System.out.println("Data is not available");
            return;
        }

        Set<Integer> matchIds2016 = new HashSet<>();
        for (Match match : matches) {
            int matchId = match.getId();
            int season = match.getSeason();
            if (season == 2016) {
                matchIds2016.add(matchId);
            }
        }

        Map<String, Integer> runsByBatsman = new HashMap<>();
        for (Delivery delivery : deliveries) {
            int matchId = delivery.getMatchId();
            if (matchIds2016.contains(matchId)) {
                int batsmanRuns = delivery.getBatsmanRuns();
                String batsman = delivery.getBatsman();
                runsByBatsman.put(batsman, runsByBatsman.getOrDefault(batsman, 0) + batsmanRuns);
            }
        }
        String topBatsman = null;
        int highestRuns = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : runsByBatsman.entrySet()) {
            if (entry.getValue() > highestRuns) {
                highestRuns = entry.getValue();
                topBatsman = entry.getKey();
            }
        }

        System.out.println("Top run scorer in year 2016");
        System.out.println(topBatsman + " : " + highestRuns);
    }

    private static void findHighestStrikeRateAgainstMIIn2015ByTeam(List<Match> matches, List<Delivery> deliveries) {
        if (matches.isEmpty() || deliveries.isEmpty()) {
            System.out.println("Data is not available");
            return;
        }

        Set<Integer> matchIds2015 = new HashSet<>();
        for (Match match : matches) {
            int matchId = match.getId();
            int season = match.getSeason();
            if (season == 2015) {
                matchIds2015.add(matchId);
            }
        }

        Map<String, Map<String, Integer>> runsScoredByTeamAndBatsman = new HashMap<>();
        Map<String, Map<String, Integer>> ballsFacedByTeamAndBatsman = new HashMap<>();
        for (Delivery delivery : deliveries) {
            if (delivery.getBowlingTeam().equals("Mumbai Indians") && matchIds2015.contains(delivery.getMatchId())) {
                String battingTeam = delivery.getBattingTeam();

                runsScoredByTeamAndBatsman.putIfAbsent(battingTeam, new HashMap<>());
                ballsFacedByTeamAndBatsman.putIfAbsent(battingTeam, new HashMap<>());

                Map<String, Integer> batsmanRuns = runsScoredByTeamAndBatsman.get(battingTeam);
                Map<String, Integer> batsmanBalls = ballsFacedByTeamAndBatsman.get(battingTeam);

                String batsman = delivery.getBatsman();
                int runsScored = delivery.getBatsmanRuns() + delivery.getWideRuns() + delivery.getNoballRuns();

                batsmanRuns.put(batsman, batsmanRuns.getOrDefault(batsman, 0) + runsScored);

                if (delivery.getWideRuns() == 0 && delivery.getNoballRuns() == 0) {
                    batsmanBalls.put(batsman, batsmanBalls.getOrDefault(batsman, 0) + 1);
                }
            }
        }

        Map<String, Map<String, Double>> batsmenHighestStrikeRateAgainstMiIn2015 = new HashMap<>();
        for (String battingTeam : runsScoredByTeamAndBatsman.keySet()) {
            Map<String, Double> strikeRateByBatsman = new HashMap<>();
            Map<String, Integer> ballsFacedByBatsmen = ballsFacedByTeamAndBatsman.get(battingTeam);
            Map<String, Integer> runsScoredByBatsmen = runsScoredByTeamAndBatsman.get(battingTeam);

            for (String batsman : ballsFacedByBatsmen.keySet()) {
                int balls = ballsFacedByBatsmen.get(batsman);
                int runs = runsScoredByBatsmen.get(batsman);
                double batsmanStrikeRate;
                if (balls > 0) {
                    batsmanStrikeRate = (double) runs / balls * 100;
                } else {
                    batsmanStrikeRate = 0.0;
                }
                strikeRateByBatsman.put(batsman, batsmanStrikeRate);
            }
            batsmenHighestStrikeRateAgainstMiIn2015.put(battingTeam, strikeRateByBatsman);
        }

        for (String battingTeam : batsmenHighestStrikeRateAgainstMiIn2015.keySet()) {
            System.out.println(battingTeam);
            Map<String, Double> batsmanStrikeRates = batsmenHighestStrikeRateAgainstMiIn2015.get(battingTeam);
            List<Map.Entry<String, Double>> batsmenSortedByStrikeRate = new ArrayList<>(batsmanStrikeRates.entrySet());
            batsmenSortedByStrikeRate.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
            System.out.println(batsmenSortedByStrikeRate.getFirst().getKey() + " : " + batsmenSortedByStrikeRate.getFirst().getValue());
        }
    }

    private static void findHighestStrikeRateAgainstMIByTeamByVenue(List<Match> matches, List<Delivery> deliveries) {
        if (matches.isEmpty() || deliveries.isEmpty()) {
            System.out.println("Data is not available");
            return;
        }

        Map<Integer, String> venueIds = new HashMap<>();
        for (Match match : matches) {
            int matchId = match.getId();
            String venue = match.getVenue();
            venueIds.put(matchId, venue);
        }

        Map<String, Map<String, Map<String, Integer>>> runsByVenueTeamBatsman = new HashMap<>();
        Map<String, Map<String, Map<String, Integer>>> ballsByVenueTeamBatsman = new HashMap<>();

        for (Delivery delivery : deliveries) {
            if (delivery.getBowlingTeam().equals("Mumbai Indians")) {
                String venue = venueIds.get(delivery.getMatchId());
                String batsman = delivery.getBatsman();
                String battingTeam = delivery.getBattingTeam();

                runsByVenueTeamBatsman.putIfAbsent(venue, new HashMap<>());
                ballsByVenueTeamBatsman.putIfAbsent(venue, new HashMap<>());

                Map<String, Map<String, Integer>> runsByTeamAndBatsman = runsByVenueTeamBatsman.get(venue);
                Map<String, Map<String, Integer>> ballsByTeamAndBatsman = ballsByVenueTeamBatsman.get(venue);

                runsByTeamAndBatsman.putIfAbsent(battingTeam, new HashMap<>());
                ballsByTeamAndBatsman.putIfAbsent(battingTeam, new HashMap<>());

                Map<String, Integer> runsByBatsman = runsByTeamAndBatsman.get(battingTeam);
                Map<String, Integer> ballsByBatsman = ballsByTeamAndBatsman.get(battingTeam);

                int runsScored = delivery.getBatsmanRuns() + delivery.getWideRuns() + delivery.getNoballRuns();

                runsByBatsman.put(batsman, runsByBatsman.getOrDefault(batsman, 0) + runsScored);

                if (delivery.getWideRuns() == 0 && delivery.getNoballRuns() == 0) {
                    ballsByBatsman.put(batsman, ballsByBatsman.getOrDefault(batsman, 0) + 1);
                }
            }
        }

        Map<String, Map<String, Map<String, Double>>> highestStrikeRateAgainstMIByVenue = new HashMap<>();
        for (String venue : ballsByVenueTeamBatsman.keySet()) {
            Map<String, Map<String, Integer>> ballsByTeamAndBatsman = ballsByVenueTeamBatsman.get(venue);
            Map<String, Map<String, Integer>> runsByTeamAndBatsman = runsByVenueTeamBatsman.get(venue);

            highestStrikeRateAgainstMIByVenue.putIfAbsent(venue, new HashMap<>());

            for (String teamName : runsByTeamAndBatsman.keySet()) {
                Map<String, Integer> runsByBatsman = runsByTeamAndBatsman.get(teamName);
                Map<String, Integer> ballsByBatsman = ballsByTeamAndBatsman.get(teamName);
                Map<String, Double> strikeRateByBatsman = new HashMap<>();

                Map<String, Map<String, Double>> strikeRateByTeamAndBatsman = highestStrikeRateAgainstMIByVenue.get(venue);
                strikeRateByTeamAndBatsman.putIfAbsent(teamName, new HashMap<>());

                for (String batsman : runsByBatsman.keySet()) {
                    int balls = ballsByBatsman.get(batsman);
                    int runs = runsByBatsman.get(batsman);
                    double strikeRate;
                    if (balls > 0) {
                        strikeRate = (double) runs / balls * 100;
                    } else {
                        strikeRate = 0.0;
                    }
                    strikeRateByBatsman.put(batsman, strikeRate);
                }
                strikeRateByTeamAndBatsman.put(teamName, strikeRateByBatsman);
            }
        }

        for (String venue : highestStrikeRateAgainstMIByVenue.keySet()) {
            System.out.println(venue);
            Map<String, Map<String, Double>> strikeRateByTeamAndBatsman = highestStrikeRateAgainstMIByVenue.get(venue);
            for (String team : strikeRateByTeamAndBatsman.keySet()) {
                System.out.print(team + " ");
                Map<String, Double> strikeRateByBatsman = strikeRateByTeamAndBatsman.get(team);
                List<Map.Entry<String, Double>> batsmenSortedByStrikeRate = new ArrayList<>(strikeRateByBatsman.entrySet());
                batsmenSortedByStrikeRate.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
                System.out.print(batsmenSortedByStrikeRate.getFirst().getKey() + " : " + batsmenSortedByStrikeRate.getFirst().getValue() + " ");
            }
            System.out.println();
        }
    }
}