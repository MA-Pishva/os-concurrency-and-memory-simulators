from FileReader import FileReader
from InternetSupportCenter import InternetSupportCenter


class Main:
    def __init__(self):
        file_reader = FileReader('customers.txt')
        supports_count = file_reader.read_supports_count()
        customers = file_reader.read_customers_data()

        internet_support_center = InternetSupportCenter(supports_count, customers)
        internet_support_center.starts()


if __name__ == "__main__":
    Main()
