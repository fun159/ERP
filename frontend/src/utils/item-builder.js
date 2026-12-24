const itemBuilder = {
  props: {
    propData: {
      type: Object,
      required: true
    }
  },
  watch: {
    optionData: {
      handler: function(value, oldValue) {
        if (this.handleRules) {
          value.rules = this.handleRules(value)
        }
        this.$store.commit('formDesign/updateItem', value)
      },
      deep: true
    }
  }
}

export default itemBuilder
