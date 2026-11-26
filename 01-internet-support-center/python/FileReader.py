class FileReader:
    def __init__(self, file_name):
        self.file = open(file_name, 'r')

    def read_supports_count(self):
        return int(self.file.readline())

    def read_customers_data(self):
        customers = []
        while True:
            line = self.file.readline()
            if not line:
                self.file.close()
                return customers
            customer = line.split()
            if not customer:
                continue
            if len(customer) == 2:
                customer.append('strong_signal')
            customers.append(customer)
