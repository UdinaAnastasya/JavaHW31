public class BonusMilesService {
    public int calculate(int price) {
        int bonusPrice = 20;  // количество рублей для получения одной бонусной мили

        int bonusMiles = price / bonusPrice; // начисленные бонусные мили
        return (bonusMiles);
    }
}
