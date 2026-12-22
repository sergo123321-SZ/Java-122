from faker import Faker

MATERIALS = ["Сталь", "Нержавеющая сталь", "Алюминий", "Дуб", "Пластик", "Полиэтилен"]
CONTENTS = ["Вода", "Нефть", "Вино", "Масло", "Бензин", "Пиво"]

faker = Faker("ru_RU")

for _ in range(10):
    print(f'barrels.add(Barrel.builder().setMaterial("{faker.random_element(MATERIALS)}").setStoring("{faker.random_element(CONTENTS)}").setVolume({faker.pyfloat(min_value=.5, max_value=500, right_digits=2)}).build());')