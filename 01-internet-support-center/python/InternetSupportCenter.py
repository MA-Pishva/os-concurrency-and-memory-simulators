from Support import Support
from threading import Semaphore


class InternetSupportCenter:
    def __init__(self, supports_count, customers):
        self.supports_count = supports_count
        self.customers = customers
        self.supports = []
        self.semaphore = Semaphore(1)

    def starts(self):
        self.ready_supports()
        self.start_supports()

    def ready_supports(self):
        for i in range(self.supports_count):
            self.supports.append(Support(self.customers, i + 1, self.semaphore))

    def start_supports(self):
        for i in range(self.supports_count):
            self.supports[i].start()
