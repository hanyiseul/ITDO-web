import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"

type FileItem = {
  title: string;
  desc: string;
}

const ruleList: FileItem[] = [
  { title: "쓰는 곳", desc: "문의 페이지의 파일 첨부 (기획서, RFP 등). 선택 입력" },
  { title: "허용 형식", desc: "pdf, doc, docx, ppt, pptx, hwp, hwpx, zip" },
  { title: "최대 크기", desc: "10MB" },
  { title: "보내는 방법", desc: "multipart/form-data. 입력값은 request 파트, 파일은 별도 파트" },
]

const stateList: FileItem[] = [
  { title: "파일 없음", desc: "파일 선택 버튼과 허용 형식 안내" },
  { title: "파일 선택됨", desc: "파일 이름, 크기, 삭제 버튼" },
  { title: "오류", desc: "형식이 다르거나 10MB를 넘을 때 안내 문구" },
]

const page = () => {
  return (
    <div className="content">
      <Title
        title="FileUploader"
        desc="아직 만들지 않은 컴포넌트입니다. 만들 때 필요한 조건을 모아 두었습니다."
      />

      <GuideBox
        title="조건"
        desc="API 명세서의 문의 첨부 기준입니다."
      >
        <ul className="typeList">
          {ruleList.map((rule) => (
            <li className="typeItem" key={rule.title}>
              <span className="typeTitle">{rule.title}</span>
              <span className="typeDesc">{rule.desc}</span>
            </li>
          ))}
        </ul>
      </GuideBox>

      <GuideBox
        title="필요한 상태"
        desc="시안에는 브라우저 기본 파일 입력창만 있어서 제안한 내용입니다."
      >
        <ul className="typeList">
          {stateList.map((state) => (
            <li className="typeItem" key={state.title}>
              <span className="typeTitle">{state.title}</span>
              <span className="typeDesc">{state.desc}</span>
            </li>
          ))}
        </ul>
      </GuideBox>
    </div>
  )
}
export default page
