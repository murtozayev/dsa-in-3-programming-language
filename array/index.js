// let arr = [1, 2, 3, 4, 5]

// arr.push(6)
// arr.pop()
// arr[2] = 10

// console.log(arr)

// Linked lists==========================================================================
// Singly Linked list ==================
// class Node {
//     constructor(value) {
//         this.value = value
//         this.next = null
//     }
// }

// class SinglyLinkedList {
//     constructor() {
//         this.head = null
//     }

//     insertAtHead(value) {
//         const newNode = new Node(value)
//         newNode.next = this.head
//         this.head = newNode
//     }

//     print() {
//         let current = this.head
//         while (current) {
//             console.log(current.value)
//             current = current.next
//         }
//     }
// }

// const sll = new SinglyLinkedList()
// sll.insertAtHead(1)
// sll.insertAtHead(2)
// sll.insertAtHead(3)
// sll.print()
// Singly Linked list ==================
// Linked lists==========================================================================

// CRUD Linked List =====================================================
class Node {
    constructor(value) {
        this.value = value
        this.next = null
    }
}

class LinkedList {
    constructor() {
        this.head = null
        this.size = 0
    }

    insertAtHead(value) {
        const newNode = new Node(value)
        newNode.next = this.head
        this.head = newNode
        this.size++
    }
    insertLast(value) {
        const newNode = new Node(value)

        if (!this.head) {
            this.head = newNode
        } else {
            let current = this.head
            while (current.next) {
                current = current.next
            }
            current.next = newNode
        }

        this.size++
    }
    insertAt(index, value) {
        if (index < 0 || index > this.size) return

        if (index === 0) return this.insertAtHead(value)

        const newNode = new Node(value)
        let current = this.head
        let prev = null
        let i = 0

        while (i < index) {
            prev = current;
            current = current.next;
            i++
        }

        newNode.next = current
        prev.next = newNode

        this.size++
    }

    updateByIndex(index, value) {
        if (index < 0 || index >= this.size) return

        let current = this.head
        let i = 0

        while (i < index) {
            current = current.next
            i++
        }

        current.value = value
    }

    removeFirst() {
        if (!this.head) return

        this.head = this.head.next
        this.size--
    }

    removeLast() {
        if (!this.head) return
        if (!this.head.next) {
            this.head = null
        } else {
            let current = this.head
            let prev = null;

            while (current.next) {
                prev = current
                current = current.next
            }

            prev.next = null
        }

        this.size--
    }

    removeByIndex(index) {
        if (index < 0 || index >= this.size) return

        if (index === 0) return this.removeFirst()

        let current = this.head
        let prev = null
        let i = 0

        while (i < index) {
            prev = current
            current = current.next
            i++
        }

        prev.next = current.next
        this.size--
    }

    print() {
        let current = this.head
        let result = ""
        while(current) {
            result += current.value + " -> "
            current = current.next
        }

        console.log(result + "null")
    }
}

let list = new LinkedList()
list.insertAtHead("Salom")
list.insertLast("Salom yana")
list.insertAtHead("Bu boshiga qo'shildi")
list.insertAt(2, "Ikkinchi indexga qo'shildi")
list.updateByIndex(2, "Ikkinchi index o'zgartirildi")
list.removeFirst()
list.removeLast()
list.removeByIndex(1)
list.print()
// CRUD Linked List =====================================================