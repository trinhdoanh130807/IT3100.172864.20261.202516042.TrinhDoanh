package hust.soict.computerscience.aims.media;

import java.util.Comparator;
import java.util.Objects;

import hust.soict.computerscience.aims.exception.NegativeCostException;

public abstract class Media implements Comparable<Media> {
	public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();
	private int id;
    private String title;
    private String category;
    private float cost;

    public Media() {
    }

    public Media(String title) {
        this.title = title;
    }

    public Media(String title, String category, float cost) {
        if (cost < 0) {
            throw new NegativeCostException("ERROR: Cost must be non-negative!");
        }
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public Media(int id, String title, String category, float cost) {
        if (cost < 0) {
            throw new NegativeCostException("ERROR: Cost must be non-negative!");
        }
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        if (cost < 0) {
            throw new NegativeCostException("ERROR: Cost must be non-negative!");
        }
        this.cost = cost;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Media)) {
            return false;
        }
        try {
            Media other = (Media) obj;
            return Objects.equals(this.title, other.title)
                    && Float.compare(this.cost, other.cost) == 0;
        } catch (NullPointerException | ClassCastException e) {
            return false;
        }
    }

    @Override
    public int compareTo(Media other) {
        if (other == null) {
            throw new NullPointerException("ERROR: Cannot compare Media to null.");
        }
        int titleComparison;
        if (this.title == null && other.title == null) {
            titleComparison = 0;
        } else if (this.title == null) {
            titleComparison = -1;
        } else if (other.title == null) {
            titleComparison = 1;
        } else {
            titleComparison = this.title.compareToIgnoreCase(other.title);
        }
        if (titleComparison != 0) {
            return titleComparison;
        }
        return Float.compare(this.cost, other.cost);
    }
}