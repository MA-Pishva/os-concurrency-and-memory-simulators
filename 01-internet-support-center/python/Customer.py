from threading import Thread
import time


class Customer(Thread):
    def __init__(self, feedback, customer_name, start_call):
        super().__init__()
        self.feedback = feedback
        self.customer_name = customer_name
        self.start_call = start_call

    def run(self):
        self.survey()

    def survey(self):
        self.fill_survey()
        if self.feedback:
            self.send_feedback()

        finish = time.perf_counter()
        print(f"{self.customer_name}'s Call Finished in {round(finish - self.start_call, 2)} second(s)")

    def fill_survey(self):
        start = time.perf_counter()
        print(f"{self.customer_name} start to fill out the survey..")
        time.sleep(0.1)
        finish = time.perf_counter()
        print(f"{self.customer_name} filled out the survey for {round(finish - start, 2)} second(s)")

    def send_feedback(self):
        start = time.perf_counter()
        print(f"{self.customer_name} start to send feedback..")
        time.sleep(0.2)
        finish = time.perf_counter()
        print(f"{self.customer_name} finished send feedback for {round(finish - start, 2)} second(s)")
