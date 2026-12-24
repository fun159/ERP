<template>
  <el-collapse :value="['1','2', '3', '4']" style="width: 100%;">
    <el-collapse-item title="基础字段" name="1">
      <draggable
        :list="base.child"
        :group="{ name: 'form-design', pull: 'clone', put: false }"
        :sort="false"
        :clone="cloneItem"
      >
        <div v-for="(item, i) in base.child" :key="i" class="cell">
          <p class="left">
            <span :class="`iconfont icon-${item.icon}`" />
          </p>
          <p class="right">{{ item.title }}</p>
        </div>
      </draggable>
    </el-collapse-item>
    <el-collapse-item title="高级字段" name="2">
      <draggable
        :list="senior.child"
        :group="{ name: 'form-design', pull: 'clone', put: false }"
        :clone="cloneItem"
        :sort="false"
      >
        <div v-for="(item, i) in senior.child" :key="i" class="cell">
          <p class="left">
            <span :class="`iconfont icon-${item.icon}`" />
          </p>
          <p class="right">{{ item.title }}</p>
        </div>
      </draggable>
    </el-collapse-item>
    <el-collapse-item title="布局字段" name="3">
      <draggable
        :list="layout.child"
        :group="{ name: 'form-design', pull: 'clone', put: false }"
        :clone="cloneItem"
        :sort="false"
      >
        <div v-for="(item, i) in layout.child" :key="i" class="cell">
          <p class="left">
            <span :class="`iconfont icon-${item.icon}`" />
          </p>
          <p class="right">{{ item.title }}</p>
        </div>
      </draggable>
    </el-collapse-item>
    <el-collapse-item title="其它字段" name="4">
      <draggable
        :list="elseItem.child"
        :group="{ name: 'form-design', pull: 'clone', put: false }"
        :clone="cloneItem"
        :sort="false"
      >
        <div v-for="(item, i) in elseItem.child" :key="i" class="cell">
          <p class="left">
            <span :class="`iconfont icon-${item.icon}`" />
          </p>
          <p class="right">{{ item.title }}</p>
        </div>
      </draggable>
    </el-collapse-item>
  </el-collapse>
</template>

<script>
import draggable from 'vuedraggable'
import formBuilderUtil from '@/utils/form-builder'

import { BASE_ITEMS, SENIOR_ITEMS, LAYOUT_ITEMS, ELSE_ITEMS } from '@/utils/items-metadata'

const base = {
  title: '基础字段',
  child: BASE_ITEMS
}

const senior = {
  title: '高级字段',
  child: SENIOR_ITEMS
}

const layout = {
  title: '布局字段',
  child: LAYOUT_ITEMS
}

const elseItem = {
  title: '其它字段',
  child: ELSE_ITEMS
}

export default {
  name: 'LeftMenu',
  components: {
    draggable
  },
  data() {
    return {
      base: base,
      senior: senior,
      layout: layout,
      elseItem: elseItem
    }
  },
  mounted() {
  },
  methods: {
    cloneItem(item) {
      return formBuilderUtil.cloneItem(item)
    }
  }
}
</script>

<style scoped>
.cell {
  cursor: move;
  float: left;
  height: 30px;
  line-height: 30px;
  width: 100px;
  background-color: #ecf5ff;
  margin: 0 10px 10px 0;
}
.cell .left {
  float: left;
  width: 27px;
  height: 100%;
  margin: 0;
}
.cell .left img {
  position: relative;
  top: -1px;
  left: 5px;
}
.cell .right {
  float: left;
  width: 73px;
  height: 100%;
  margin: 0;
}
.iconfont  {
  margin-left: 5px;
}
</style>

