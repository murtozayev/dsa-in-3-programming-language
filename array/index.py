# # arr = [1,2,3,4,5]

# # arr.append(6)
# # arr.pop()
# # arr[2] = 10

# # print(arr)

# # Singly Linked List ==================================================================
# class Node:
#     def __init__(this, value):
#         this.value = value
#         this.next = None
        
# class LinkedList:
#     def __init__(this):
#         this.head = None
        
#     def insert_at_head(this, value):
#         new_node = Node(value)
#         new_node.next = this.head
#         this.head = new_node
        
#     def print(this):
#         current = this.head
#         while current:
#             print(current.value)
#             current = current.next
            
# sll = LinkedList()

# sll.insert_at_head(1)
# sll.insert_at_head(2)
# sll.insert_at_head(3)
# sll.print()
# # Singly Linked List ==================================================================

# Linked list CRUD full =================================================
class Node:
    def __init__(this, value):
        this.value = value
        this.next = None
        
class LinkedList:
    def __init__(this):
        this.head = None
        this.size = 0
        
    def insert_head(this, value):
        new_node = Node(value)
        new_node.next = this.head
        this.head = new_node
        this.size += 1
        
    def insert_last(this, value):
        new_node = Node(value)
        if this.head is None:
            this.head = new_node
        else:
            current = this.head
            while current.next:
                current = current.next
            current.next = new_node
        this.size+=1
        
    def insert_by_index(this, index, value):
        if index < 0 or index > this.size:
            return
        
        if index == 0:
            return this.insert_head(value)
        
        new_node = Node(value)
        
        current =this.head
        prev = None
        i = 0
        
        while i < index:
            prev = current
            current = current.next
            i += 1
            
        prev.next = new_node
        new_node.next = current
        this.size+=1
        
    def update_by_index(this, index,value):
        if index < 0 or index >= this.size:
            return
        
        current = this.hand
        i = 0
        while i < index:
            current = current.next
            i += 1
            
        current.value = value
        
    def remove_first(this):
        if not this.head:
            return
        if not this.head.next:
            this.head = None
        else:
            current = this.head
            prev = None
            
            while current.next:
                prev = current
                current = current.next
                
            prev.next = None
            this.size -= 1
            
    def remove_by_index(this, index):
        if index < 0 or index >= this.size:
            return
        if index == 0:
            return this.remove_first()
        
        current = this.head
        prev = None
        i = 0
        
        while i < index:
            prev = current
            current = current.next
            i += 1
            
        prev.next = current.next
        this.size -= 1
        
    def print(this):
        current = this.head
        result = ""
        while current:
            result = str(current.value) + " -> "
            current = current.next
            
        print(result + "null")

list = LinkedList()
list.insert_head("Bu birinchi qatordagi")
list.insert_last("Bu oxiridagi value")
list.insert_by_index(1, "Bu birinchi indexga qo'shildi")
list.print()
# Linked list CRUD full =================================================