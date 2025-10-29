<template>
  <div class="random-menu">
    <div class="card">
      <div class="header">
        <h2>🎲 随机菜单生成器</h2>
        <p class="subtitle">让我们为您推荐今天的美食搭配</p>
      </div>

      <div class="generate-section">
        <button
          @click="generateMenu"
          :disabled="loading"
          class="btn btn-success generate-btn"
        >
          {{ loading ? '生成中...' : '🎯 生成今日菜单' }}
        </button>
      </div>

      <div v-if="error" class="error-message">
        <p>{{ error }}</p>
        <button @click="error = ''" class="btn btn-secondary">关闭</button>
      </div>

      <div v-if="dailyMenu" class="daily-menu-result">
        <div class="result-header">
          <h3>🍽️ {{ formatDate(dailyMenu.date) }} 的推荐菜单</h3>
          <div class="menu-stats">
            <span class="stat-item">
              <strong>{{ getTotalMenuCount() }}</strong> 道菜品
            </span>
          </div>
        </div>

        <div class="menu-categories">
          <div v-if="dailyMenu.breakfast" class="menu-category">
            <div class="category-header breakfast">
              <h4>🌅 早餐</h4>
              <span class="menu-count">1 道</span>
            </div>
            <div class="menu-items">
              <div class="menu-card breakfast">
                <h5>{{ dailyMenu.breakfast.name }}</h5>
                <p v-if="dailyMenu.breakfast.description">{{ dailyMenu.breakfast.description }}</p>
              </div>
            </div>
          </div>

          <div v-if="dailyMenu.lunch" class="menu-category">
            <div class="category-header lunch">
              <h4>🌞 午餐</h4>
              <span class="menu-count">1 道</span>
            </div>
            <div class="menu-items">
              <div class="menu-card lunch">
                <h5>{{ dailyMenu.lunch.name }}</h5>
                <p v-if="dailyMenu.lunch.description">{{ dailyMenu.lunch.description }}</p>
              </div>
            </div>
          </div>

          <div v-if="dailyMenu.dinner" class="menu-category">
            <div class="category-header dinner">
              <h4>🌙 晚餐</h4>
              <span class="menu-count">1 道</span>
            </div>
            <div class="menu-items">
              <div class="menu-card dinner">
                <h5>{{ dailyMenu.dinner.name }}</h5>
                <p v-if="dailyMenu.dinner.description">{{ dailyMenu.dinner.description }}</p>
              </div>
            </div>
          </div>

          <div v-if="dailyMenu.snacks && dailyMenu.snacks.length > 0" class="menu-category">
            <div class="category-header snack">
              <h4>🍿 小食</h4>
              <span class="menu-count">{{ dailyMenu.snacks.length }} 道</span>
            </div>
            <div class="menu-items">
              <div
                v-for="menu in dailyMenu.snacks"
                :key="menu.id"
                class="menu-card snack"
              >
                <h5>{{ menu.name }}</h5>
                <p v-if="menu.description">{{ menu.description }}</p>
              </div>
            </div>
          </div>
        </div>

        <div class="action-buttons">
          <button @click="generateMenu" class="btn btn-primary">
            🔄 重新生成
          </button>
          <button @click="shareMenu" class="btn btn-secondary">
            📋 复制菜单
          </button>
        </div>
      </div>

      <div v-else-if="!loading" class="empty-state">
        <div class="empty-icon">🍽️</div>
        <h3>还没有生成菜单</h3>
        <p>点击上方按钮开始生成您的专属菜单吧！</p>
      </div>
    </div>
  </div>
</template>

<script>
import { menuApi } from '../services/api'

export default {
  name: 'RandomMenu',
  data() {
    return {
      dailyMenu: null,
      loading: false,
      error: ''
    }
  },
  methods: {
    async generateMenu() {
      this.loading = true
      this.error = ''
      
      try {
        const response = await menuApi.generateRandomMenu()
        this.dailyMenu = response.data
      } catch (error) {
        console.error('生成随机菜单失败:', error)
        if (error.response && error.response.status === 400) {
          this.error = '菜单数据不足，请先添加更多菜品后再试'
        } else {
          this.error = '生成菜单失败，请检查后端服务是否正常运行'
        }
      } finally {
        this.loading = false
      }
    },
    getTotalMenuCount() {
      if (!this.dailyMenu) return 0
      
      let count = 0
      if (this.dailyMenu.breakfast) count += 1
      if (this.dailyMenu.lunch) count += 1
      if (this.dailyMenu.dinner) count += 1
      if (this.dailyMenu.snacks) count += this.dailyMenu.snacks.length
      
      return count
    },
    formatDate(dateString) {
      if (!dateString) return '今日'
      const date = new Date(dateString)
      return date.toLocaleDateString('zh-CN', {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        weekday: 'long'
      })
    },
    shareMenu() {
      if (!this.dailyMenu) return
      
      let menuText = `${this.formatDate(this.dailyMenu.date)} 推荐菜单\n\n`
      
      if (this.dailyMenu.breakfast) {
        menuText += '🌅 早餐:\n'
        menuText += `• ${this.dailyMenu.breakfast.name}\n\n`
      }
      
      if (this.dailyMenu.lunch) {
        menuText += '🌞 午餐:\n'
        menuText += `• ${this.dailyMenu.lunch.name}\n\n`
      }
      
      if (this.dailyMenu.dinner) {
        menuText += '🌙 晚餐:\n'
        menuText += `• ${this.dailyMenu.dinner.name}\n\n`
      }
      
      if (this.dailyMenu.snacks && this.dailyMenu.snacks.length > 0) {
        menuText += '🍿 小食:\n'
        this.dailyMenu.snacks.forEach(menu => {
          menuText += `• ${menu.name}\n`
        })
      }
      
      navigator.clipboard.writeText(menuText).then(() => {
        alert('菜单已复制到剪贴板！')
      }).catch(() => {
        alert('复制失败，请手动复制菜单内容')
      })
    }
  }
}
</script>

<style scoped>
.random-menu {
  max-width: 1000px;
  margin: 0 auto;
}

.header {
  text-align: center;
  margin-bottom: 2rem;
}

.header h2 {
  font-size: 2rem;
  margin-bottom: 0.5rem;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.subtitle {
  color: #666;
  font-size: 1.1rem;
}

.generate-section {
  text-align: center;
  margin-bottom: 2rem;
}

.generate-btn {
  font-size: 1.2rem;
  padding: 1rem 2rem;
  border-radius: 50px;
  box-shadow: 0 4px 20px rgba(81, 207, 102, 0.3);
}

.error-message {
  background: #f8d7da;
  color: #721c24;
  padding: 1rem;
  border-radius: 5px;
  margin-bottom: 2rem;
  text-align: center;
}

.daily-menu-result {
  animation: fadeInUp 0.5s ease-out;
}

@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.result-header {
  text-align: center;
  margin-bottom: 2rem;
  padding-bottom: 1rem;
  border-bottom: 2px solid #eee;
}

.result-header h3 {
  font-size: 1.5rem;
  margin-bottom: 1rem;
  color: #333;
}

.menu-stats {
  display: flex;
  justify-content: center;
  gap: 2rem;
}

.stat-item {
  color: #666;
  font-size: 1rem;
}

.menu-categories {
  display: grid;
  gap: 2rem;
  margin-bottom: 2rem;
}

.menu-category {
  background: #f8f9fa;
  border-radius: 10px;
  padding: 1.5rem;
}

.category-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
  padding-bottom: 0.5rem;
  border-bottom: 2px solid;
}

.category-header.breakfast {
  border-color: #ffc107;
}

.category-header.lunch {
  border-color: #17a2b8;
}

.category-header.dinner {
  border-color: #dc3545;
}

.category-header.snack {
  border-color: #28a745;
}

.category-header h4 {
  font-size: 1.25rem;
  margin: 0;
}

.menu-count {
  background: rgba(0,0,0,0.1);
  padding: 0.25rem 0.75rem;
  border-radius: 20px;
  font-size: 0.875rem;
  font-weight: 600;
}

.menu-items {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 1rem;
}

.menu-card {
  background: white;
  padding: 1rem;
  border-radius: 8px;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
  border-left: 4px solid;
}

.menu-card.breakfast {
  border-color: #ffc107;
}

.menu-card.lunch {
  border-color: #17a2b8;
}

.menu-card.dinner {
  border-color: #dc3545;
}

.menu-card.snack {
  border-color: #28a745;
}

.menu-card h5 {
  margin: 0 0 0.5rem 0;
  font-size: 1.1rem;
  color: #333;
}

.menu-card p {
  margin: 0;
  color: #666;
  font-size: 0.9rem;
  line-height: 1.4;
}

.action-buttons {
  display: flex;
  justify-content: center;
  gap: 1rem;
  flex-wrap: wrap;
}

.empty-state {
  text-align: center;
  padding: 4rem 2rem;
  color: #666;
}

.empty-icon {
  font-size: 4rem;
  margin-bottom: 1rem;
}

.empty-state h3 {
  margin-bottom: 1rem;
  color: #333;
}

.empty-state p {
  font-size: 1.1rem;
}

@media (max-width: 768px) {
  .header h2 {
    font-size: 1.5rem;
  }

  .menu-items {
    grid-template-columns: 1fr;
  }

  .action-buttons {
    flex-direction: column;
    align-items: center;
  }

  .action-buttons .btn {
    width: 100%;
    max-width: 300px;
  }
}
</style>