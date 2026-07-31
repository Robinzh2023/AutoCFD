// drawAxis(xAis, yAxis) {
//   this.background = '';
//   this.$refs.VueCanvasDrawing.reset();
//   // console.log(this.$refs.VueCanvasDrawing)
//   const width = this.$refs.VueCanvasDrawing.width;
//   const height = this.$refs.VueCanvasDrawing.height;
//   // eslint-disable-next-line no-unused-vars
//   const AXIS_ORIGIN = { x: 0, y: height };
//   // y轴顶点位置
//   const AXIS_TOP = 0;
//   // x轴顶点位置
//   const AXIS_RIGHT = width;
//   // 横向刻度线间距
//   // eslint-disable-next-line no-unused-vars
//   const HORIZONTAL_TICK_SPACING = 10;
//   // 垂直刻度线间距
//   const VERTICAL_TICK_SPACING = 10;
//   //  X轴长度
//   // eslint-disable-next-line no-unused-vars
//   const AXIS_WIDTH = AXIS_RIGHT - AXIS_ORIGIN.x;
//   // y轴长度
//   // eslint-disable-next-line no-unused-vars
//   const AXIS_HEIGHT = AXIS_ORIGIN.y - AXIS_TOP;
//   // y轴上的点的最大值
//   const NUM_VERTICAL_TICKS = yAxis;
//   const NUM_HORIZONTAL_TICKS = xAis;
//   const TICK_WIDTH = 10;
//   const AXIS_LINEWIDTH = 2.0;
//   const AXIS_COLOR = '#A0A1A7';

//   // 绘制坐标轴
//   this.$refs.VueCanvasDrawing.context.strokeStyle = AXIS_COLOR;
//   this.$refs.VueCanvasDrawing.context.lineWidth = AXIS_LINEWIDTH;
//   this.$refs.VueCanvasDrawing.context.beginPath();
//   this.$refs.VueCanvasDrawing.context.moveTo(AXIS_ORIGIN.x, AXIS_ORIGIN.y);
//   this.$refs.VueCanvasDrawing.context.lineTo(AXIS_RIGHT, AXIS_ORIGIN.y);
//   this.$refs.VueCanvasDrawing.context.stroke();
//   // Y轴
//   this.$refs.VueCanvasDrawing.context.beginPath();
//   this.$refs.VueCanvasDrawing.context.moveTo(AXIS_ORIGIN.x, AXIS_ORIGIN.y);
//   this.$refs.VueCanvasDrawing.context.lineTo(AXIS_ORIGIN.x, AXIS_TOP);
//   this.$refs.VueCanvasDrawing.context.stroke();

//   // 绘制网格
//   this.$refs.VueCanvasDrawing.context.strokeStyle = 'lightgray';
//   this.$refs.VueCanvasDrawing.context.lineWidth = 0.5;
//   // eslint-disable-next-line prefer-const
//   // const stepX = 100 / xAis
//   // const stepY = 100 / yAxis
//   const stepX = 25;
//   const stepY = 25;
//   for (let i = stepX + 0.5; i < width; i += stepX) {
//     this.$refs.VueCanvasDrawing.context.beginPath();
//     this.$refs.VueCanvasDrawing.context.moveTo(i, 0);
//     this.$refs.VueCanvasDrawing.context.lineTo(i, height);
//     this.$refs.VueCanvasDrawing.context.stroke();
//   }

//   for (let i = stepY + 0.5; i < height; i += stepY) {
//     this.$refs.VueCanvasDrawing.context.beginPath();
//     this.$refs.VueCanvasDrawing.context.moveTo(0, i);
//     this.$refs.VueCanvasDrawing.context.lineTo(width, i);
//     this.$refs.VueCanvasDrawing.context.stroke();
//   }
//   // 绘制刻度
//   let deltaY;
//   for (let i = 1; i < NUM_VERTICAL_TICKS; i++) {
//     this.$refs.VueCanvasDrawing.context.beginPath();
//     // 每5第五个刻度为长的小刻度
//     if (i % 5 === 0) deltaY = TICK_WIDTH;
//     else deltaY = TICK_WIDTH / 2;

//     this.$refs.VueCanvasDrawing.context.moveTo(
//       AXIS_ORIGIN.x - deltaY,
//       AXIS_ORIGIN.y - i * VERTICAL_TICK_SPACING,
//     );
//     this.$refs.VueCanvasDrawing.context.lineTo(
//       AXIS_ORIGIN.x + deltaY,
//       AXIS_ORIGIN.y - i * VERTICAL_TICK_SPACING,
//     );
//     this.$refs.VueCanvasDrawing.context.stroke();
//   }

//   let deltaX;
//   for (let i = 1; i < NUM_HORIZONTAL_TICKS; i++) {
//     this.$refs.VueCanvasDrawing.context.beginPath();
//     // 每5第五个刻度为长的小刻度
//     if (i % 5 === 0) deltaX = TICK_WIDTH;
//     else deltaX = TICK_WIDTH / 2;

//     this.$refs.VueCanvasDrawing.context.moveTo(
//       AXIS_ORIGIN.x + i * HORIZONTAL_TICK_SPACING,
//       AXIS_ORIGIN.y - deltaX,
//     );
//     this.$refs.VueCanvasDrawing.context.lineTo(
//       AXIS_ORIGIN.x + i * HORIZONTAL_TICK_SPACING,
//       AXIS_ORIGIN.y + deltaX,
//     );
//     this.$refs.VueCanvasDrawing.context.stroke();
//   }

//   this.background = this.$refs.VueCanvasDrawing.save();
//   this.$refs.VueCanvasDrawing.reset();
//   this.coordinatesArr = [];
//   this.coordinatesLen = 0;
// },
