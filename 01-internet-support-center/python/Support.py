import random
from threading import Thread
import time
from Customer import Customer


class Support(Thread):
    def __init__(self, customers, support_id, semaphore):
        super().__init__()
        self.customers = customers
        self.support_id = support_id
        self.total_time = 0.0
        self.semaphore = semaphore

    def run(self):
        self.answer_call()

    def answer_call(self):
        while True:
            self.semaphore.acquire()
            if self.customers:
                customer = self.customers.pop(0)
                self.semaphore.release()

                customer_name, counsel_type, call_signal, feedback, start_time = self.analysis_data(customer)
                counsel_time = self.counsel_time(counsel_type, call_signal)
                rest_time = self.calculate_rest_time(counsel_time)

                print(f"Support {self.support_id} answered the {customer_name}'s call for counseling about {counsel_type}")

                self.counseling(counsel_time)
                finish = time.perf_counter()

                print(f"Support {self.support_id} finished {customer_name}'s counseling in {round(finish - start_time, 2)} second(s)")

                customer_thread = Customer(feedback, customer_name, start_time)
                customer_thread.start()

                self.rest_support(rest_time)
            else:
                self.semaphore.release()
                break

    def rest_support(self, seconds):
        print(f"Support {self.support_id} will Rest for {seconds} second(s)")
        time.sleep(seconds)
        print(f"Support {self.support_id} Rest is Finished..")

    @staticmethod
    def analysis_data(customer):
        return customer[0], customer[1], customer[2], random.choice([True, False]), time.perf_counter()

    @staticmethod
    def counseling(seconds):
        time.sleep(seconds)

    @staticmethod
    def counsel_time(counsel_type, call_signal):
        seconds = 0.0
        if counsel_type == 'sale':
            seconds = 0.3
        elif counsel_type == 'technical':
            seconds = 0.5
        elif counsel_type == 'config':
            seconds = 0.2

        if call_signal.startswith('strong'):
            return seconds
        return seconds + 0.1

    def calculate_rest_time(self, counsel_time):
        self.total_time += counsel_time
        if self.total_time >= 1.0:
            self.total_time = 0.0
            return 0.6
        return 0.1
