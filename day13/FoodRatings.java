class FoodRatings {

    static class Food {
        String name;
        String cuisine;
        int rating;

        Food(String name, String cuisine, int rating) {
            this.name = name;
            this.cuisine = cuisine;
            this.rating = rating;
        }
    }

    Map<String, Food> foodMap;
    Map<String, TreeSet<Food>> cuisineMap;

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {

        foodMap = new HashMap<>();
        cuisineMap = new HashMap<>();

        Comparator<Food> comparator = (a, b) -> {

            if (a.rating != b.rating) {
                return Integer.compare(b.rating, a.rating);
            }

            return a.name.compareTo(b.name);
        };

        for (int i = 0; i < foods.length; i++) {

            Food food = new Food(foods[i], cuisines[i], ratings[i]);

            foodMap.put(foods[i], food);

            cuisineMap.putIfAbsent(
                cuisines[i],
                new TreeSet<>(comparator)
            );

            cuisineMap.get(cuisines[i]).add(food);
        }
    }

    public void changeRating(String food, int newRating) {

        Food current = foodMap.get(food);

        TreeSet<Food> set = cuisineMap.get(current.cuisine);

        // Remove before modifying rating
        set.remove(current);

        current.rating = newRating;

        // Reinsert with updated rating
        set.add(current);
    }

    public String highestRated(String cuisine) {

        return cuisineMap.get(cuisine).first().name;
    }
}