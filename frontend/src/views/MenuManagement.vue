<template>
  <div class="menu-management">
    <div class="card">
      <h2>添加新菜单</h2>
      <form @submit.prevent="addMenu" class="menu-form">
        <div class="form-row">
          <div class="form-group">
            <label class="form-label">菜名</label>
            <input
              v-model="newMenu.name"
              type="text"
              class="form-input"
              placeholder="请输入菜名"
              required
            />
          </div>
          <div class="form-group">
            <label class="form-label">类型</label>
            <select v-model="newMenu.type" class="form-select" required>
              <option value="">请选择类型</option>
              <option value="BREAKFAST">早餐</option>
              <option value="LUNCH">午餐</option>
              <option value="DINNER">晚餐</option>
              <option value="SNACK">小食</option>
            </select>
          </div>
        </div>
        <div class="form-group">
          <label class="form-label">描述</label>
          <textarea
            v-model="newMenu.description"
            class="form-textarea"
            placeholder="请输入菜品描述（可选）"
          ></textarea>
        </div>
        <button type="submit" class="btn btn-primary" :disabled="loading">
          {{ loading ? '添加中...' : '添加菜单' }}
        </button>
      </form>
    </div>

    <div class="card">
      <div class="menu-header">
        <h2>菜单列表</h2>
        <div class="filter-buttons">
          <button
            @click="filterType = ''"
            :class="['btn', filterType === '' ? 'btn-primary' : 'btn-secondary']"
          >
            全部 ({{ menus.length }})
          </button>
          <button
            @click="filterType = 'BREAKFAST'"
            :class="['btn', filterType === 'BREAKFAST' ? 'btn-primary' : 'btn-secondary']"
          >
            早餐 ({{ getMenuCountByType('BREAKFAST') }})
          </button>
          <button
            @click="filterType = 'LUNCH'"
            :class="['btn', filterType === 'LUNCH' ? 'btn-primary' : 'btn-secondary']"
          >
            午餐 ({{ getMenuCountByType('LUNCH') }})
          </button>
          <button
            @click="filterType = 'DINNER'"
            :class="['btn', filterType === 'DINNER' ? 'btn-primary' : 'btn-secondary']"
          >
            晚餐 ({{ getMenuCountByType('DINNER') }})
          </button>
          <button
            @click="filterType = 'SNACK'"
            :class="['btn', filterType === 'SNACK' ? 'btn-primary' : 'btn-secondary']"
          >
            小食 ({{ getMenuCountByType('SNACK') }})
          </button>
        </div>
      </div>

      <div v-if="filteredMenus.length === 0" class="empty-state">
        <p>{{ filterType ? `暂无${getTypeLabel(filterType)}菜单` : '暂无菜单，请先添加一些菜品' }}</p>
      </div>

      <div v-else class="menu-grid">
        <div v-for="menu in filteredMenus" :key="menu.id" class="menu-item">
          <div class="menu-item-header">
            <span :class="['menu-type', menu.type]">{{ getTypeLabel(menu.type) }}</span>
            <button @click="deleteMenu(menu.id)" class="btn-delete" title="删除">
              ❌
            </button>
          </div>
          <h3 class="menu-name">{{ menu.name }}</h3>
          <p v-if="menu.description" class="menu-description">{{ menu.description }}</p>
          <div class="menu-meta">
            <small>创建时间: {{ formatDate(menu.createdAt) }}</small>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { menuApi } from '../services/api'

export default {
  name: 'MenuManagement',
  data() {
    return {
      menus: [],
      filterType: '',
      loading: false,
      newMenu: {
        name: '',
        type: '',
        description: ''
      }
    }
  },
  computed: {
    filteredMenus() {
      if (!this.filterType) {
        return this.menus
      }
      return this.menus.filter(menu => menu.type === this.filterType)
    }
  },
  async mounted() {
    await this.loadMenus()
  },
  methods: {
    async loadMenus() {
      try {
        const response = await menuApi.getAllMenus()
        this.menus = response.data
      } catch (error) {
        console.error('加载菜单失败:', error)
        alert('加载菜单失败，请检查后端服务是否正常运行')
      }
    },
    async addMenu() {
      if (!this.newMenu.name.trim() || !this.newMenu.type) {
        alert('请填写菜名和类型')
        return
      }

      this.loading = true
      try {
        await menuApi.addMenu(this.newMenu)
        this.newMenu = { name: '', type: '', description: '' }
        await this.loadMenus()
        alert('菜单添加成功！')
      } catch (error) {
        console.error('添加菜单失败:', error)
        alert('添加菜单失败，请重试')
      } finally {
        this.loading = false
      }
    },
    async deleteMenu(id) {
      if (!confirm('确定要删除这个菜单吗？')) {
        return
      }

      try {
        await menuApi.deleteMenu(id)
        await this.loadMenus()
        alert('菜单删除成功！')
      } catch (error) {
        console.error('删除菜单失败:', error)
        alert('删除菜单失败，请重试')
      }
    },
    getMenuCountByType(type) {
      return this.menus.filter(menu => menu.type === type).length
    },
    getTypeLabel(type) {
      const labels = {
        BREAKFAST: '早餐',
        LUNCH: '午餐',
        DINNER: '晚餐',
        SNACK: '小食'
      }
      return labels[type] || type
    },
    formatDate(dateString) {
      if (!dateString) return ''
      return new Date(dateString).toLocaleString('zh-CN')
    }
  }
}
</script>

<style scoped>
.menu-management {
  max-width: 1200px;
  margin: 0 auto;
}

.menu-form {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.form-row {
  display: grid;
  grid-template-columns: 2fr 1fr;
  gap: 1rem;
}

.menu-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
  flex-wrap: wrap;
  gap: 1rem;
}

.filter-buttons {
  display: flex;
  gap: 0.5rem;
  flex-wrap: wrap;
}

.btn-secondary {
  background: #6c757d;
  color: white;
}

.btn-secondary:hover {
  background: #5a6268;
  transform: translateY(-1px);
}

.menu-item-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 1rem;
}

.btn-delete {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 1rem;
  opacity: 0.7;
  transition: opacity 0.3s;
}

.btn-delete:hover {
  opacity: 1;
}

.menu-name {
  font-size: 1.25rem;
  font-weight: 600;
  color: #333;
  margin-bottom: 0.5rem;
}

.menu-description {
  color: #666;
  line-height: 1.5;
  margin-bottom: 1rem;
}

.menu-meta {
  color: #999;
  font-size: 0.875rem;
  border-top: 1px solid #eee;
  padding-top: 0.5rem;
}

.empty-state {
  text-align: center;
  padding: 3rem;
  color: #666;
}

.empty-state p {
  font-size: 1.1rem;
}

@media (max-width: 768px) {
  .form-row {
    grid-template-columns: 1fr;
  }

  .menu-header {
    flex-direction: column;
    align-items: stretch;
  }

  .filter-buttons {
    justify-content: center;
  }
}
</style>