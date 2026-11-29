package Model;

public class SearchFilter {
    private CityZone zone;
    private double minPrice;
    private double maxPrice;
    private PropertyStatus status;
    private PropertyType type;
    private SortOption sortBy;
    
    public SearchFilter (CityZone zone, double minPrice, double maxPrice,
                         PropertyStatus status, PropertyType type, SortOption sortBy) {
        this.zone = zone;
        this.minPrice = minPrice;
        if (minPrice < 0) {
            throw new IllegalArgumentException("Minimum Price can't be less than 0");
        }
        this.maxPrice = maxPrice;
        if (maxPrice < minPrice) {
            throw new IllegalArgumentException("Minimum price cant be higher than max price. Please select a different range");
        }
        this.status = status;
        this.type = type;
        this.sortBy = sortBy;
    }

    public CityZone getZone() {
        return zone;
    }
    public double getMinPrice() {
        return minPrice;
    }

    public double getMaxPrice() {
        return maxPrice;
    }

    public PropertyStatus getStatus() {
        return status;
    }

    public PropertyType getType() {
        return type;
    }

    public SortOption getSortBy() {
        return sortBy;
    }
}
