"""
Simple function that finds the difference between two lists. It reads input from two external text files.

"""


import sys
def not_followers():
    sys.stdout.reconfigure(encoding="utf-8")

    with open("followers.txt", "r", encoding="utf-8") as file:
        lines = [line.strip() for line in file]

    followers = []
    for index, line in enumerate(lines):
            followers.append(line)

    with open("following.txt", "r", encoding="utf-8") as file:
        lines = [line.strip() for line in file]

    following = []

    for index, line in enumerate(lines):
            following.append(line)

    not_followers = []
    for user in following:
        if user not in followers:
            not_followers.append(user)

    not_followers_final = []

    index = 0
    for name in not_followers:
        
        if index %2 !=0:
            not_followers_final.append(name)
        index +=1

    return not_followers_final
    

not_followers()