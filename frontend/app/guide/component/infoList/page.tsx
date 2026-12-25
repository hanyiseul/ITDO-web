import GuideBox from "@/shared/components/guideBox/GuideBox"
import InfoList from "@/shared/components/InfoList/InfoList"
import Title from "@/shared/components/Title/Title"

const infoList = [
  { title: "MAIL", desc: "name@example.com" },
  { title: "TEL", desc: "010-1234-5678" },
  { title: "PM", desc: "홍길동 · 웹서비스팀" },
]

const basicCode = `const infoList = [
  { title: "MAIL", desc: "name@example.com" },
  { title: "TEL", desc: "010-1234-5678" },
  { title: "PM", desc: "홍길동 · 웹서비스팀" },
]

<InfoList items={infoList} />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="InfoList"
        desc="이름과 값이 짝을 이루는 목록입니다. 배열을 items로 넘깁니다."
      />

      <GuideBox
        title="기본"
        code={basicCode}
        collapsible
      >
        <InfoList items={infoList} />
      </GuideBox>
    </div>
  )
}
export default page
