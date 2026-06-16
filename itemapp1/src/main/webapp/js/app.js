const { createApp, ref, reactive, computed, onMounted } = Vue;
createApp({
    setup() {
        const items = ref([]);
        const loaded = ref(false);
        const searchTerm = ref('');
        const form = reactive({
            name: '',
            type: '',
            contact: '',
            publish_date: ''
        });
        const editIndex = ref(-1);

        const filteredItems = computed(() => {
            const term = searchTerm.value.trim().toLowerCase();
            if (!term) return items.value;
            return items.value.filter(item =>
                item.name.toLowerCase().includes(term) ||
                item.type.toLowerCase().includes(term) ||
                item.contact.toLowerCase().includes(term) ||
                String(item.publish_date).includes(term)
            );
        });

        // 获取数据
        function loadData() {
            fetch('ItemServlet')
                .then(response => response.json())
                .then(data => {
                    items.value = data;
                    loaded.value = true;
                })
                .catch(error => console.error('数据加载失败', error));
        }

        function sortByDate() {
            items.value.sort((a, b) => new Date(b.publish_date) - new Date(a.publish_date));
        }

        // 保存物品
        function saveItem() {
            if (!form.name.trim()) {
                alert('请输入物品名称');
                return;
            }
            if (editIndex.value === -1) {
                addItemToServer({ ...form });
            } else {
                const itemId = items.value[editIndex.value].id;
                updateItemToServer(itemId, { ...form });
            }
        }

        // 添加物品
        function addItemToServer(newItem) {
            fetch('ItemServlet', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(newItem)
            })
                .then(response => {
                    if (!response.ok) throw new Error('服务器异常');
                    return response.json();
                })
                .then(saved => {
                    items.value.push(saved);
                    resetForm();
                })
                .catch(error => {
                    console.error('添加失败', error);
                    alert('添加失败');
                });
        }

        // 更新物品
        function updateItemToServer(id, updatedItem) {
            fetch(`ItemServlet?id=${id}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(updatedItem)
            })
                .then(response => {
                    if (!response.ok) throw new Error('服务器异常');
                    return response.json();
                })
                .then(() => {
                    items.value[editIndex.value] = { id, ...updatedItem };
                    resetForm();
                })
                .catch(error => {
                    console.error('修改失败', error);
                    alert('修改失败');
                });
        }

        function editItem(item) {
            editIndex.value = items.value.indexOf(item);
            Object.assign(form, item);
        }

        // 删除物品
        function deleteItem(item) {
            if (!confirm('确定删除该物品吗?')) return;
            const index = items.value.indexOf(item);
            const itemId = item.id;

            fetch(`ItemServlet?id=${itemId}`, {
                method: 'DELETE'
            })
                .then(response => {
                if (!response.ok) throw new Error('服务器异常');
                return response.json();
            })
                .then(() => {
                    if (index > -1) items.value.splice(index, 1);
                    if (index === editIndex.value) resetForm();
                })
                .catch(error => {
                    console.error('删除失败', error);
                    alert('删除失败');
                });
        }

        function resetForm() {
            Object.assign(form, { name: '', type: '', contact: '', publish_date: '' });
            editIndex.value = -1;
        }

        onMounted(() => {
            loadData();
        });

        return {
            items,
            loaded,
            searchTerm,
            form,
            editIndex,
            filteredItems,
            loadData,
            sortByDate,
            saveItem,
            editItem,
            deleteItem,
            resetForm
        };
    }
}).mount('#app');
